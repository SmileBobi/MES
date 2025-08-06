package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.GaugeFeign;
import cn.com.pinai.center.bean.api.req.GaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.GAUGE_EXPORT)
public class GaugeExcelExportHandler implements ExcelExportHandler<GaugeOutput, GaugePageQueryReq> {

    @Resource
    private GaugeFeign gaugeFeign;

    @Override
    public Class<GaugeOutput> getHeadClass() {
        return GaugeOutput.class;
    }

    @Override
    public Class<GaugePageQueryReq> getParamClass() {
        return GaugePageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "治具列表";
    }

    @Override
    public FmExportApi<GaugeOutput, GaugePageQueryReq> getExportApi() {
        return gaugeFeign;
    }
}
