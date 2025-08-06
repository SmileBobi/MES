package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ResistanceReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ResistanceReportOutput;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmExportApi;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.RESISTANCE_REPORT_EXPORT)
public class ResistanceExcelExportHandler implements ExcelExportHandler<ResistanceReportOutput, MaterialProduceReportPageQueryReq> {

    @Resource
    private ResistanceReportFeign resistanceReportFeign;

    @Override
    public Class<ResistanceReportOutput> getHeadClass() {
        return ResistanceReportOutput.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "电阻报工列表";
    }

    @Override
    public FmExportApi<ResistanceReportOutput, MaterialProduceReportPageQueryReq> getExportApi() {
        return resistanceReportFeign;
    }
}
