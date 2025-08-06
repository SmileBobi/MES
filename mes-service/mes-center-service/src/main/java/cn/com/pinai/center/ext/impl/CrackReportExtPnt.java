package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.*;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.CustomSwitchRepository;
import cn.com.pinai.center.repository.MaterialPointRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.core.constant.CustomSwitchEnum;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.user.enums.CrackOperationTypeEnum;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import io.netty.util.internal.StringUtil;
import org.apache.commons.lang3.StringUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 开裂检测报工分机
 *
 * @author pinai
 * @date 2023/08/29
 */
@Extension(bizId = ReportTypeConstant.CRACK)
public class CrackReportExtPnt extends AbstractReportExtPnt<CrackDetectionReportEntity> {
    @Resource
    private ProductionErrorRepository productionErrorRepository;
    @Resource
    private MaterialPointRepository materialPointRepository;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private CustomSwitchRepository customSwitchRepository;

    @Override
    protected void report(CrackDetectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {

        Integer result = baseMaterialProduceReportEntity.getResult();
        // 去t_material_point查询该序列号报工记录
        List<MaterialPointEntity> crackRecord = materialPointRepository.listByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType());

        if (crackRecord.size() == 0) {
            if (CrackOperationTypeEnum.EQUIPMENT_FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType()) ||
                    CrackOperationTypeEnum.PERSON_FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
                baseMaterialProduceReportEntity.setResult(OkNgEnum.NG.getCode());
            }
            super.report(baseMaterialProduceReportEntity, reportEntity);
        }
        if (!StringUtil.isNullOrEmpty(baseMaterialProduceReportEntity.getPoint())) {
            // 往t_material_point子表里添加信息
            MaterialPointEntity materialPointEntity = new MaterialPointEntity();
            materialPointEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            materialPointEntity.setResult(result);
            materialPointEntity.setOperationType(baseMaterialProduceReportEntity.getOperationType());
            materialPointEntity.setPointId(baseMaterialProduceReportEntity.getPoint());
            materialPointEntity.setExtraInfo(baseMaterialProduceReportEntity.getExtraInfo());
            materialPointEntity.setReportCount(baseMaterialProduceReportEntity.getReportCount());
            materialPointEntity.setCreateUser(TokenHelper.getUserId());
            materialPointEntity.setUpdateUser(TokenHelper.getUserId());
            materialPointEntity.setCreateTime(new Date());
            materialPointEntity.setUpdateTime(new Date());
            materialPointRepository.add(materialPointEntity);
        }
    }

    /**
     * 重新父类锁定逻辑，unlock时不走锁定逻辑
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    @Override
    public void checkLock(CrackDetectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        boolean currentProduceReported = reportEntity.getOldReportList().stream()
                .anyMatch(item -> item.getReportLock().equals(ReportLockStateEnum.LOCKED.getState()));
        if (StringUtils.isNotBlank(baseMaterialProduceReportEntity.getErrorCode())) {
            if (!"unLock".equals(baseMaterialProduceReportEntity.getErrorCode())) {
                Assert.isFalse(currentProduceReported, ReportResponseCode.REPORT_IS_LOCKED);
            } else {
                baseMaterialProduceReportEntity.setErrorCode(null);
            }
        }
    }

    @Override
    protected void checkRepeatReport(CrackDetectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {

        // 在总次数内可以重复报工
        Integer reportCount = baseMaterialProduceReportEntity.getReportCount();
        // 去t_material_point查询该序列号已报工几次
        Integer count = materialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        // 若超过总次数则不让重复报工
        Assert.isFalse(count >= reportCount, ReportResponseCode.CRACK_DETECTION_REPORT_REPEAT_JUDGMENT);

        // 无论初判还是复判，相同点位的只可以报一次，不可以重复报多次
        MaterialPointEntity materialPointEntity = materialPointRepository.getOneByConditions(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getPoint(), baseMaterialProduceReportEntity.getOperationType());
        Assert.isFalse(ObjectUtil.isNotEmpty(materialPointEntity), ReportResponseCode.CRACK_DETECTION_POINT_REPORT_REPEAT_JUDGMENT, baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getPoint());

        // 查询初判记录
        List<MaterialProduceReportEntity> firstJudgmentRecord = materialProduceReportRepository.getAllFirstJudgmentCrackRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        // 已有初判，不管人工还是设备，初判都只能一次
        if (CrackOperationTypeEnum.EQUIPMENT_FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType()) ||
                CrackOperationTypeEnum.PERSON_FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            if (CollectionUtil.isNotEmpty(firstJudgmentRecord)) {
                List<MaterialPointEntity> materialPointEntities = materialPointRepository.listByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), firstJudgmentRecord.get(0).getOperationType());
                if (CollectionUtil.isNotEmpty(materialPointEntities)) {
                    // 不可重复初判
                    Assert.isFalse(CollectionUtil.isNotEmpty(firstJudgmentRecord) && materialPointEntities.size() >= materialPointEntities.get(0).getReportCount(), ReportResponseCode.CRACK_DETECTION_REPORT_REPEAT_FIRST_JUDGMENT);
                }
            }
        }

        // 设备复判
        if (CrackOperationTypeEnum.EQUIPMENT_REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {

            // 不允许直接复判报工
            Assert.isFalse(CollectionUtil.isEmpty(firstJudgmentRecord), ReportResponseCode.UNBOUND_REPORT_REPEAT_JUDGMENT);
            // 人工初判NG不允许机台复判，需要人工进行复判(排除解绑)
            Assert.isFalse(firstJudgmentRecord.get(0).getOperationType().equals(CrackOperationTypeEnum.PERSON_FIRST_JUDGMENT.getType()) &&
                    UnBindSignEnum.BIND_SIGN_ENUM.getCode().equals(firstJudgmentRecord.get(0).getUnbindSign()), ReportResponseCode.NO_ALLOW_EQUIPMENT_REPEAT_JUDGMENT);

            // 查找t_material_point最新的一条初判记录
            List<MaterialPointEntity> materialPointEntities = materialPointRepository.listByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), CrackOperationTypeEnum.EQUIPMENT_FIRST_JUDGMENT.getType());

            Date compareDate = null;
            if (CollectionUtil.isEmpty(materialPointEntities)) {
                // 说明是导入的
                compareDate = firstJudgmentRecord.get(0).getOperationTime();
            } else {
                // 以下是正常报工的
                compareDate = materialPointEntities.get(0).getCreateTime();
            }
            // 复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(compareDate), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
        }

        // 人工复判
        if (CrackOperationTypeEnum.PERSON_REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            // 初判记录为空，不允许直接复判报工
            Assert.isFalse(CollectionUtil.isEmpty(firstJudgmentRecord), ReportResponseCode.UNBOUND_REPORT_REPEAT_JUDGMENT);

            // 查找t_material_point最新的一条记录
            List<MaterialPointEntity> materialPointEntities = new ArrayList<>();
            // 判断初判是人工还是设备
            if (firstJudgmentRecord.get(0).getOperationType().equals(CrackOperationTypeEnum.PERSON_FIRST_JUDGMENT.getType())) {
                // 人工初判
                materialPointEntities = materialPointRepository.listByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), CrackOperationTypeEnum.PERSON_FIRST_JUDGMENT.getType());
            } else {
                // 设备初判
                // 查询是否有设备复判记录
                List<MaterialProduceReportEntity> list = materialProduceReportRepository.getAllEquipmentRepeatCrackRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                // 不允许直接人工复判报工，必须先设备复判，才能进行人工复判
                Assert.isFalse(CollectionUtil.isEmpty(list), ReportResponseCode.UNBOUND_REPORT_REPEAT_PERSON_JUDGMENT);
                // 设备复判已OK，无需人工复判
                Assert.isFalse(list.get(0).getResult().equals(OkNgEnum.OK.getCode()), ReportResponseCode.NO_PERSON_JUDGMENT);
            }

            Date compareDate = null;
            if (CollectionUtil.isEmpty(materialPointEntities)) {
                // 说明是导入的
                compareDate = firstJudgmentRecord.get(0).getOperationTime();
            } else {
                // 以下是正常报工的
                compareDate = materialPointEntities.get(0).getCreateTime();
            }
            // 复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(compareDate), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
        }

    }


    @Override
    protected void increOrderOkQty(CrackDetectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 去t_material_point查询该序列号已报工几次
        Integer count = materialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        // 当已报工报工次数达到总报工次数时，若报工结果都是ok，工单完成数量+1
        if (isOk(baseMaterialProduceReportEntity) || (baseMaterialProduceReportEntity.getReportCount() == 1 && count == 0)) {
            super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
            // 更新总记录的结果为ok
            materialProduceReportRepository.updateCrackMaterial(ReportTypeEnum.CRACK.getType(), baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType(), OkNgEnum.OK.getCode());
        }
    }

    @Override
    protected void increOrderNgQty(CrackDetectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 去t_material_point查询该序列号已报工几次
        Integer count = materialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        // 当已报工报工次数达到总报工次数时，若报工结果只要存在一个ng，工单ng数量+1
        if (!isOk(baseMaterialProduceReportEntity) && baseMaterialProduceReportEntity.getReportCount() == count + 1) {
            super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);
        }
        if (OkNgEnum.NG.getCode().equals(baseMaterialProduceReportEntity.getResult())) {
            // 更新总记录的结果为ng
            materialProduceReportRepository.updateCrackMaterial(ReportTypeEnum.CRACK.getType(), baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType(), OkNgEnum.NG.getCode());
        }
        CustomSwitchEntity customSwitchEntity = customSwitchRepository.getOneByCategory(CustomSwitchEnum.设备复判.getCategory());
        //设备复判开关开启，且为设备初判，且为NG，则进行复判
        if (customSwitchEntity != null && YesOrNotEnum.YES.getStatus().equals(customSwitchEntity.getStatus())) {
            if (CrackOperationTypeEnum.EQUIPMENT_FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType()) && baseMaterialProduceReportEntity.getResult().equals(OkNgEnum.NG.getCode())) {
                // EC2714KL001设备复判
                if ("EC2714KL001".equals(baseMaterialProduceReportEntity.getEquipmentId())) {
                    super.rejudication(baseMaterialProduceReportEntity, reportEntity);
                }
            }
        }
    }

    @Override
    protected void beforeReport(CrackDetectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        // 去t_material_point查询该序列号已报工几次
        Integer count = materialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        if (lastReportDetail != null && count == 0) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }

    public boolean isOk(CrackDetectionReportEntity baseMaterialProduceReportEntity) {
        Integer reportCount = baseMaterialProduceReportEntity.getReportCount();
        // 查询该序列号所有报工记录的结果
        return materialPointRepository.listOk(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).size() == reportCount;
    }

}
