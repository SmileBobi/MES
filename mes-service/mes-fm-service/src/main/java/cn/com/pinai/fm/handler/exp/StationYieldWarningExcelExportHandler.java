package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.StationYieldWarningFeign;
import cn.com.pinai.center.bean.api.req.StationYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.StationYieldWarningOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.STATION_YIELD_WARNING_EXPORT)
public class StationYieldWarningExcelExportHandler implements ExcelExportHandler<StationYieldWarningOutput, StationYieldWarningPageQueryReq> {

    @Resource
    private StationYieldWarningFeign stationYieldWarningFeign;

    @Override
    public Class<StationYieldWarningOutput> getHeadClass() {
        return StationYieldWarningOutput.class;
    }

    @Override
    public Class<StationYieldWarningPageQueryReq> getParamClass() {
        return StationYieldWarningPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "工站良率统计列表";
    }

    @Override
    public FmExportApi<StationYieldWarningOutput, StationYieldWarningPageQueryReq> getExportApi() {
        return stationYieldWarningFeign;
    }
}
