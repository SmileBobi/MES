package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.ReportEntity;
import cn.com.pinai.center.bean.entity.SolderPadInspectionReportEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.RepeatJudgmentStatusEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.SolderPadMaterialPointRepository;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import io.netty.util.internal.StringUtil;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * 焊盘检验报工
 *
 * @author ljz
 */
@Extension(bizId = ReportTypeConstant.SOLDER_PAD)
public class SolderPadInspectionReportExtPnt extends AbstractReportExtPnt<SolderPadInspectionReportEntity> {
    @Resource
    private SolderPadMaterialPointRepository solderPadMaterialPointRepository;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Override
    protected void report(SolderPadInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {

        Integer result = baseMaterialProduceReportEntity.getResult();
        // 去t_material_point查询该序列号报工记录
        List<SolderPadMaterialPointEntity> records = solderPadMaterialPointRepository.listByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType());

        if (records.size() == 0) {
            if (CCDOperationTypeEnum.FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
                baseMaterialProduceReportEntity.setResult(OkNgEnum.NG.getCode());
            }
            super.report(baseMaterialProduceReportEntity, reportEntity);
        }
        if (!StringUtil.isNullOrEmpty(baseMaterialProduceReportEntity.getPoint())) {
            // 往t_solder_pad_material_point子表里添加信息
            SolderPadMaterialPointEntity SolderPadMaterialPointEntity = new SolderPadMaterialPointEntity();
            SolderPadMaterialPointEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            SolderPadMaterialPointEntity.setResult(result);
            SolderPadMaterialPointEntity.setOperationType(baseMaterialProduceReportEntity.getOperationType());
            SolderPadMaterialPointEntity.setPointId(baseMaterialProduceReportEntity.getPoint());
            SolderPadMaterialPointEntity.setExtraInfo(baseMaterialProduceReportEntity.getExtraInfo());
            SolderPadMaterialPointEntity.setReportCount(baseMaterialProduceReportEntity.getReportCount());
            SolderPadMaterialPointEntity.setCreateUser(TokenHelper.getUserId());
            SolderPadMaterialPointEntity.setUpdateUser(TokenHelper.getUserId());
            SolderPadMaterialPointEntity.setCreateTime(new Date());
            SolderPadMaterialPointEntity.setUpdateTime(new Date());
            solderPadMaterialPointRepository.add(SolderPadMaterialPointEntity);
        }
    }

    @Override
    protected void checkRepeatReport(SolderPadInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {

        // 在总次数内可以重复报工
        Integer reportCount = baseMaterialProduceReportEntity.getReportCount();
        // 去t_solder_pad_material_point查询该序列号已报工几次
        Integer count = solderPadMaterialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();

        // 无论初判还是复判，相同点位的只可以报一次，不可以重复报多次
        SolderPadMaterialPointEntity SolderPadMaterialPointEntity = solderPadMaterialPointRepository.getOneByConditions(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getPoint(), baseMaterialProduceReportEntity.getOperationType());
        Assert.isFalse(ObjectUtil.isNotEmpty(SolderPadMaterialPointEntity), ReportResponseCode.CRACK_DETECTION_POINT_REPORT_REPEAT_JUDGMENT, baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getPoint());

        //初判
        if (CCDOperationTypeEnum.FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            // 若超过总次数则不让重复报工
            Assert.isFalse(count >= reportCount, ReportResponseCode.CRACK_DETECTION_REPORT_REPEAT_JUDGMENT);
        }


        //复判
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {

            // 查询是否有初判记录
            List<MaterialProduceReportEntity> crackRecord = materialProduceReportRepository.getAllFirstJudgmentSolderRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            // 不允许直接复判报工
            Assert.isFalse(crackRecord.size() == RepeatJudgmentStatusEnum.ERROR_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.UNBOUND_REPORT_REPEAT_JUDGMENT);

            // 若超过总次数则不让重复报工
            Assert.isFalse(count >= reportCount, ReportResponseCode.CRACK_DETECTION_REPORT_REPEAT_JUDGMENT);

            // 查找t_solder_pad_material_point最新的一条初判记录
            List<SolderPadMaterialPointEntity> SolderPadMaterialPointEntities = solderPadMaterialPointRepository.listByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), CCDOperationTypeEnum.FIRST_JUDGMENT.getType());

            Date compareDate = null;
            if (CollectionUtil.isEmpty(SolderPadMaterialPointEntities)) {
                // 说明是导入的
                compareDate = crackRecord.get(0).getOperationTime();
            } else {
                // 以下是正常报工的
                compareDate = SolderPadMaterialPointEntities.get(0).getCreateTime();
            }
            // 复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(compareDate), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
        }

    }


    @Override
    protected void increOrderOkQty(SolderPadInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 去t_material_point查询该序列号已报工几次
        Integer count = solderPadMaterialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        // 当已报工报工次数达到总报工次数时，若报工结果都是ok，工单完成数量+1
        if (isOk(baseMaterialProduceReportEntity) || (baseMaterialProduceReportEntity.getReportCount() == 1 && count == 0)) {
            super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
            // 更新总记录的结果为ok
            materialProduceReportRepository.updateCrackMaterial(ReportTypeEnum.SOLDER_PAD.getType(), baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType(), OkNgEnum.OK.getCode());
        }
    }

    @Override
    protected void increOrderNgQty(SolderPadInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 去t_material_point查询该序列号已报工几次
        Integer count = solderPadMaterialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        // 当已报工报工次数达到总报工次数时，若报工结果只要存在一个ng，工单ng数量+1
        if (!isOk(baseMaterialProduceReportEntity) && baseMaterialProduceReportEntity.getReportCount() == count + 1) {
            super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);
        }
        if (OkNgEnum.NG.getCode().equals(baseMaterialProduceReportEntity.getResult())) {
            // 更新总记录的结果为ng
            materialProduceReportRepository.updateCrackMaterial(ReportTypeEnum.SOLDER_PAD.getType(), baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType(), OkNgEnum.NG.getCode());
        }

    }

    @Override
    protected void beforeReport(SolderPadInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        // 去t_material_point查询该序列号已报工几次
        Integer count = solderPadMaterialPointRepository.countByMaterialProductionCodeAndOperationType(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).intValue();
        if (lastReportDetail != null && count == 0) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }

    public boolean isOk(SolderPadInspectionReportEntity baseMaterialProduceReportEntity) {
        Integer reportCount = baseMaterialProduceReportEntity.getReportCount();
        // 查询该序列号所有报工记录的结果
        return solderPadMaterialPointRepository.listOk(baseMaterialProduceReportEntity.getMaterialProductionCode(), baseMaterialProduceReportEntity.getOperationType()).size() == reportCount;
    }
}
