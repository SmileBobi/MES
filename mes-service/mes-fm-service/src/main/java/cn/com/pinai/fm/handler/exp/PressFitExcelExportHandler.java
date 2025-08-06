package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.PressFitReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PressFitReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PRESS_FIT_REPORT_EXPORT)
public class PressFitExcelExportHandler implements ExcelExportHandler<PressFitReportOutput, MaterialProduceReportPageQueryReq> {

    @Resource
    private PressFitReportFeign pressFitReportFeign;

    @Override
    public Class<PressFitReportOutput> getHeadClass() {
        return PressFitReportOutput.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "压合报工列表";
    }

    @Override
    public FmExportApi<PressFitReportOutput, MaterialProduceReportPageQueryReq> getExportApi() {
        return pressFitReportFeign;
    }
}
