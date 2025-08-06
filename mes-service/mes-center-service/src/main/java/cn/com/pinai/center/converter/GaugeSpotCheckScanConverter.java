package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.GaugeSpotCheckEndScanReq;
import cn.com.pinai.center.bean.api.req.GaugeSpotCheckScanReq;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckEndScanEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckScanEntity;
import org.mapstruct.Mapper;

;

@Mapper(componentModel = "spring")
public interface GaugeSpotCheckScanConverter {
    GaugeSpotCheckScanEntity gaugeSpotCheckDOScanToEntity(GaugeSpotCheckScanReq gaugeSpotCheckScanReq);

    GaugeSpotCheckEndScanEntity gaugeSpotCheckDOEndScanToEntity(GaugeSpotCheckEndScanReq gaugeSpotCheckEndScanReq);

}