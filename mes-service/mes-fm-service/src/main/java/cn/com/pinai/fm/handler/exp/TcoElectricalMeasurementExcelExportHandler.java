package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.TcoElectricalMeasurementFeign;
import cn.com.pinai.center.bean.api.req.TcoElectricalMeasurementPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoElectricalMeasurementOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.TCO_ELECTRICAL_MEASUREMENT_IMPORT)
public class TcoElectricalMeasurementExcelExportHandler implements ExcelExportHandler<TcoElectricalMeasurementOutInfo, TcoElectricalMeasurementPageQueryReq> {

    @Resource
    private TcoElectricalMeasurementFeign feign;

    @Override
    public Class<TcoElectricalMeasurementOutInfo> getHeadClass() {
        return TcoElectricalMeasurementOutInfo.class;
    }

    @Override
    public Class<TcoElectricalMeasurementPageQueryReq> getParamClass() {
        return TcoElectricalMeasurementPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "TCO电测数据列表";
    }

    @Override
    public FmExportApi<TcoElectricalMeasurementOutInfo, TcoElectricalMeasurementPageQueryReq> getExportApi() {
        return feign;
    }
}
