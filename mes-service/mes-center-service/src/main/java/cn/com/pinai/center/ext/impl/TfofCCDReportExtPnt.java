package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.api.entity.CCDAutomationImageDataEntity;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.OtherReportTypeConstant;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.service.CCDReportPointService;
import cn.com.pinai.center.service.LaserPointDataService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.exception.BaseException;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.base.Functions;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 3514CCD报告分机
 *
 * @author junhe
 * @date 2024/04/09
 */
@Slf4j
@Extension(bizId = OtherReportTypeConstant.CCD)
public class TfofCCDReportExtPnt extends AbstractReportExtPnt<TfofCCDReportEntity> {

    @Resource
    private ReportMsgCacheService reportMsgCacheService;
    @Resource
    private CCDReportPointService ccdReportPointService;

    @Override
    public ReportEntity report(TfofCCDReportEntity baseMaterialProduceReportEntity) {
        // 设置报工操作人和报工时间
        baseMaterialProduceReportEntity.setOperationUser(TokenHelper.getUserId());
        if (baseMaterialProduceReportEntity.getOperationTime() == null) {
            baseMaterialProduceReportEntity.setOperationTime(new Date());
        }
        // 获取数据
        ReportEntity reportEntity = this.initData(baseMaterialProduceReportEntity);
        // 报工校验
        super.check(baseMaterialProduceReportEntity, reportEntity);
        this.beforeReport(baseMaterialProduceReportEntity, reportEntity);
        // 判断点位数是否已达到总点位数
        boolean reportSuccess = isReportSuccess(baseMaterialProduceReportEntity, reportEntity);
        if (reportSuccess) {
            boolean isOK = isOK(baseMaterialProduceReportEntity);
            // 执行报工
            try {
                baseMaterialProduceReportEntity.setReportType(ReportTypeEnum.CCD.getType());
                if (isOK) {
                    baseMaterialProduceReportEntity.setResult(OkNgEnum.OK.getCode());
                }else{
                    baseMaterialProduceReportEntity.setResult(OkNgEnum.NG.getCode());
                }
                this.report(baseMaterialProduceReportEntity, reportEntity);
            } catch (BaseException e) {
                log.error("报工失败，报工数据：{}", JSONUtil.toJsonStr(reportEntity));
                super.reportError(baseMaterialProduceReportEntity, reportEntity);
                throw e;
            }
            if (isOK) {
                this.reportOk(baseMaterialProduceReportEntity, reportEntity);
            } else {
                this.reportNg(baseMaterialProduceReportEntity, reportEntity);
            }
        }
        baseMaterialProduceReportEntity.setReportType(OtherReportTypeConstant.CCD);
        return reportEntity;
    }

    @Override
    protected void otherCheck(TfofCCDReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.otherCheck(baseMaterialProduceReportEntity, reportEntity);
        // MES使用明细表记录以上信息，每次记录前需进行验证
        // 序列号对应点位信息在记录表中是否重复，重复提示：序列号对应点位1重复报工
        List<Integer> reportPoints = baseMaterialProduceReportEntity.getPointData().stream().map(CCDAutomationImageDataEntity::getSerialNum).collect(Collectors.toList());
        List<TfofCCDPointDataEntity> serialNums = ccdReportPointService.getPointsByCode(baseMaterialProduceReportEntity.getMaterialProductionCode(),reportPoints);
        if (CollectionUtil.isNotEmpty(serialNums)) {
            List<String> points = serialNums.stream().map(TfofCCDPointDataEntity::getPointId).map(Functions.toStringFunction()).collect(Collectors.toList());
            Assert.isFalse(points.size() != 0, ReportResponseCode.CCD_POINT_IS_EXIST, String.join(",", points));
        }
    }

    @Override
    public void beforeReport(TfofCCDReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 保存CCD明细表信息
        List<CCDAutomationImageDataEntity> list =  baseMaterialProduceReportEntity.getPointData();
        for (CCDAutomationImageDataEntity pointData:list) {
            TfofCCDPointDataEntity ccdPoint = new TfofCCDPointDataEntity();
            ccdPoint.setEquipmentId(baseMaterialProduceReportEntity.getEquipmentId());
            ccdPoint.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            ccdPoint.setGaugeCode(baseMaterialProduceReportEntity.getAbrasivesCode());
            ccdPoint.setPointId(pointData.getSerialNum());
            ccdPoint.setTag(pointData.getTag());
            ccdPoint.setResult(pointData.getResult());
            ccdPoint.setFileAddress(pointData.getFileAddress());
            ccdPoint.setTotalPoint(baseMaterialProduceReportEntity.getTotalPoint());
            ccdPoint.setCreateUser(TokenHelper.getUserId());
            ccdPoint.setCreateTime(new Date());
            ccdReportPointService.add(ccdPoint);
        }



    }

    /**
     * 判断点位数是否已达到总点位数，如已满足，生成激光焊接报工记录
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     * @return
     */
    private boolean isReportSuccess(TfofCCDReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
//        pointDataService.countByCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        //根据物料序列号获取点位数量
        Long totalCount = ccdReportPointService.getSizebyCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        List<TfofCCDPointDataEntity> ccdPoints = ccdReportPointService.getPointsByMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            Boolean okFlag = true;
        for(TfofCCDPointDataEntity ccdPoint:ccdPoints){
            if(OkNgEnum.NG.equals(ccdPoint.getResult())){
                okFlag = false;
                break;
            }
        }
        if(totalCount.intValue() == baseMaterialProduceReportEntity.getTotalPoint()&&okFlag){
            return true;
        }else{
            return false;
        }

    }

    /**
     * 判断所有点位结果，全部ok则报工OK否则报工Ng
     *
     * @param baseMaterialProduceReportEntity
     * @return
     */
    private boolean isOK(TfofCCDReportEntity baseMaterialProduceReportEntity) {
//        pointDataService.countByCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        //根据物料序列号获取点位
        List<TfofCCDPointDataEntity> ccdPoints = ccdReportPointService.getPointsByMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        return  ccdPoints.stream().noneMatch(ccdPoint -> OkNgEnum.NG.getCode().equals(ccdPoint.getResult()));
    }
}
