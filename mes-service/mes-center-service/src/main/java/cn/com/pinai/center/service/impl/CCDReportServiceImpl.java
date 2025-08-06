package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.CCDAutomationImageDataEntity;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.ext.ReportExtPnt;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.CCDReportService;
import cn.com.pinai.center.service.LaserPointDataService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.extension.ExtensionExecutor;
import cn.com.pinai.core.extension.dto.BizScenario;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
@Service
public class CCDReportServiceImpl implements CCDReportService {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private ExtensionExecutor extensionExecutor;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Resource
    private LaserPointDataService laserPointDataService;

    @Override
    public Response CCDReport(CCDReceiveDataEntity entity) {
        CCDReportEntity reportEntity = materialProduceReportConverter.CCDDataEnityToReportEntity(entity);
        reportEntity.setExtraInfo(JSON.toJSONString(entity.getImgList()));
        reportEntity.setReportType(ReportTypeEnum.CCD.getType());
        extensionExecutor.execute(ReportExtPnt.class, BizScenario.valueOf(reportEntity.getReportType()), ext -> ext.report(reportEntity));
        return Response.OK_VOID;
    }

    @Override
    public ReportCensusEntity CCDCensus(CensusDataEntity entity) {
        ReportCensusQueryEntity queryEntity = materialProduceReportConverter.dataEntityToQueryEntity(entity);
        return materialProduceReportRepository.getReportCensus(queryEntity);
    }

    @Override
    public Response checkReport(CheckReportDataEntity entity) {
        CCDReportEntity ccdReportEntity = materialProduceReportConverter.ReportDataEnityToCCDReportEntity(entity);
        return extensionExecutor.execute(ReportExtPnt.class,
                BizScenario.valueOf(ccdReportEntity.getReportType()),
                ext -> ext.checkReport(ccdReportEntity));
    }

    @Override
    public Response CCDNewReport(TfofCCDReportEntity entity) {

        entity.setExtraInfo(JSON.toJSONString(entity.getPointData()));
        GaugeCacheEntity gaugeCache = reportMsgCacheService.getGaugeCache(entity.getAbrasivesCode());
        if (ObjectUtil.isNull(gaugeCache)) {
            throw new BusinessException(BasicDataResponseCode.GAUGE_CODE_IS_ERROR, entity.getAbrasivesCode());
        }
        //从redis获取治具的序列号集合
        List<String> productionCodes = gaugeCache.getProductionCodes();

        if (productionCodes.size() <= 0) {
            reportMsgCacheService.delGaugeCache(entity.getAbrasivesCode());
            return Response.OK_VOID;
        }
        List<CCDAutomationImageDataEntity> list =  entity.getPointData();
        if(CollectionUtils.isEmpty(list)){
            throw new BusinessException(BasicDataResponseCode.POINT_DATA_IS_NULL);
        }
        //根据治具编码，序列号找出激活焊接报工数据
        List<LaserPointDataEntity> laserList = laserPointDataService.getLaserListByGaugeCodeAndMaterialProductionCode(entity.getAbrasivesCode(),productionCodes);
        if (CollectionUtil.isEmpty(laserList)) {
            throw new BusinessException(BasicDataResponseCode.LASER_POINT_NOT_EXIST, entity.getAbrasivesCode());
        }
        Map<String,String> map = new HashMap<>();
        for(LaserPointDataEntity laser:laserList){
            if(ObjectUtil.isNotEmpty(laser)){
                map.put(laser.getTag()+laser.getMaterialProductionCode(),laser.getMaterialProductionCode());
            }
        }
        for(CCDAutomationImageDataEntity report:list){
            for(String materialProductionCode:productionCodes){
                if(map.containsKey(report.getTag()+materialProductionCode)){
                    entity.setMaterialProductionCode(map.get(report.getTag()+materialProductionCode));
                    List<CCDAutomationImageDataEntity> pointData = new ArrayList<>();
                    pointData.add(report);
                    entity.setPointData(pointData);
                    extensionExecutor.execute(ReportExtPnt.class,
                            BizScenario.valueOf(entity.getReportType()),
                            ext -> ext.report(entity));
                }
            }

        }
        return Response.OK_VOID;
    }
}