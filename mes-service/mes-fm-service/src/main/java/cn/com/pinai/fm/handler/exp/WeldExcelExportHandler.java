package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.WeldReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.WeldReportOutInfo;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmExportApi;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.WELD_REPORT_EXPORT)
public class WeldExcelExportHandler implements ExcelExportHandler<WeldReportOutInfo, MaterialProduceReportPageQueryReq> {

    @Resource
    private WeldReportFeign weldReportFeign;

    @Override
    public Class<WeldReportOutInfo> getHeadClass() {
        return WeldReportOutInfo.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "焊接报工列表";
    }

    @Override
    public FmExportApi<WeldReportOutInfo, MaterialProduceReportPageQueryReq> getExportApi() {
        return weldReportFeign;
    }
}
