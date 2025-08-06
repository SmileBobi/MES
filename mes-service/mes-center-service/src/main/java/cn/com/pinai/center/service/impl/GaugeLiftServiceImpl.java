package cn.com.pinai.center.service.impl;


import cn.com.pinai.center.bean.api.entity.CCDAutomationImageDataEntity;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.WeldBeforeReportRepository;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
@Service
public class GaugeLiftServiceImpl implements GaugeLiftService {

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Resource
    private CCDReportPointService ccdReportPointService;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Override
    @Transactional
    public List<GaugeLiftUnbindReturnDataEntity> gaugeLiftUnbind(String gaugeCode) {
        List<GaugeLiftUnbindReturnDataEntity> list = new ArrayList<>();
        //根据治具号找到对应两个产品序列号
        GaugeCacheEntity gaugeCache = reportMsgCacheService.getGaugeCache(gaugeCode);
        Assert.notNull(gaugeCache, ReportResponseCode.GAUGE_IS_NOT_EXIST);
        //从redis获取治具的序列号集合,根据治具号无法找到产品或CCD结果，提示报错：未找到产品CCD信息
        List<String> productionCodes = gaugeCache.getProductionCodes();
        Assert.notEmpty(productionCodes, ReportResponseCode.CCD_IS_NOT_EXIST);
        //根据序列号集合从CCD明细表查询产品摆放位置，查询CCD报工结果信息
        for (int i = 0; i < productionCodes.size(); i++) {
            GaugeLiftUnbindReturnDataEntity gaugeLiftUnbindReturnDataEntity = new GaugeLiftUnbindReturnDataEntity();
            String materialProductionCode = productionCodes.get(i);
            List<TfofCCDPointDataEntity> ccdPoints = ccdReportPointService.getPointsByMaterialProductionCode(materialProductionCode);
            MaterialProduceReportEntity reportEntity = new MaterialProduceReportEntity();
            if(!ccdPoints.isEmpty()) {
                gaugeLiftUnbindReturnDataEntity.setTag(ccdPoints.get(0).getTag());
                //查询CCD报工结果信息
                MaterialProduceReportEntity entity = materialProduceReportRepository.getByProductionCodeAndReportType(materialProductionCode,ReportTypeEnum.CCD.getType());

                if(entity!=null){
                    Assert.notNull(entity,ReportResponseCode.REPORT_IS_NOT_EXIST,entity.getMaterialProductionCode());
                    reportEntity.setMaterialProductionCode(entity.getMaterialProductionCode());
                    reportEntity.setResult(entity.getResult());
                }else{
                    reportEntity.setMaterialProductionCode(materialProductionCode);
                    reportEntity.setResult(0);
                }
                gaugeLiftUnbindReturnDataEntity.setMaterialProduceReportEntity(reportEntity);
                list.add(gaugeLiftUnbindReturnDataEntity);
            }else{
                reportEntity.setMaterialProductionCode(materialProductionCode);
                reportEntity.setResult(0);
                gaugeLiftUnbindReturnDataEntity.setMaterialProduceReportEntity(reportEntity);
                list.add(gaugeLiftUnbindReturnDataEntity);
            }
        }
        //解绑
        reportMsgCacheService.delGaugeCache(gaugeCode);
        return list;
    }
}