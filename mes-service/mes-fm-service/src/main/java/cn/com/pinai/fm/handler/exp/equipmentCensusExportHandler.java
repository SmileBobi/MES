package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.EquipmentCensusFeign;
import cn.com.pinai.center.bean.api.req.CensusQueryReq;
import cn.com.pinai.center.bean.api.resp.EquipmentCensusReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.EQUIPMENT_CENSUS_EXPORT)
public class equipmentCensusExportHandler implements ExcelExportHandler<EquipmentCensusReportOutInfo, CensusQueryReq> {

    @Resource
    private EquipmentCensusFeign equipmentCensusFeign;

    @Override
    public Class<EquipmentCensusReportOutInfo> getHeadClass() {
        return EquipmentCensusReportOutInfo.class;
    }

    @Override
    public Class<CensusQueryReq> getParamClass() {
        return CensusQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "设备良率统计列表";
    }

    @Override
    public FmExportApi<EquipmentCensusReportOutInfo, CensusQueryReq> getExportApi() {
        return equipmentCensusFeign;
    }
}
