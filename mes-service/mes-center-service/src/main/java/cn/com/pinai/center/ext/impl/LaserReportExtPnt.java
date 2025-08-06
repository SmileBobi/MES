package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.GaugeCacheEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.ProductLaserReportEntity;
import cn.com.pinai.center.bean.entity.ReportEntity;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.extension.Extension;
import cn.hutool.core.util.ObjectUtil;
import com.mysql.cj.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 激光焊接报告分机
 *
 * @author pinai
 * @date 2022/01/15
 */
@Extension(bizId = ReportTypeConstant.LASER)
public class LaserReportExtPnt extends AbstractReportExtPnt<ProductLaserReportEntity> {

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Override
    protected void reportOk(ProductLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.reportOk(baseMaterialProduceReportEntity, reportEntity);

        if (StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getExtraInfo())) {
            return;
        }

        GaugeCacheEntity gaugeCache = reportMsgCacheService.getGaugeCache(baseMaterialProduceReportEntity.getExtraInfo());
        if (ObjectUtil.isNull(gaugeCache)) {
            return;
        }

        List<String> productionCodes = gaugeCache.getProductionCodes();
        productionCodes.removeIf(item -> baseMaterialProduceReportEntity.getMaterialProductionCode().equals(item));
        if (productionCodes.size() <= 0) {
            reportMsgCacheService.delGaugeCache(gaugeCache.getGaugeCode());
        } else {
            reportMsgCacheService.setGaugeCache(gaugeCache.getGaugeCode(), gaugeCache);
        }
    }

    @Override
    protected void increOrderOkQty(ProductLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //复判需要处理重复报工问题
        if (repeatReport(reportEntity)) {
            super.handleRepeatReport(reportEntity);
        }
        //super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void increOrderNgQty(ProductLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        if (repeatReport(reportEntity)) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void beforeReport(ProductLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }

    protected boolean repeatReport(ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            return true;
        }
        return false;
    }
}
