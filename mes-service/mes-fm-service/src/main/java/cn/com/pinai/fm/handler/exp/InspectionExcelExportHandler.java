package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.InspectionReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectionReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.INSPECTION_REPORT_EXPORT)
public class InspectionExcelExportHandler implements ExcelExportHandler<InspectionReportOutput, MaterialProduceReportPageQueryReq> {

    @Resource
    private InspectionReportFeign inspectionReportFeign;

    @Override
    public Class<InspectionReportOutput> getHeadClass() {
        return InspectionReportOutput.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "总检报工列表";
    }

    @Override
    public FmExportApi<InspectionReportOutput, MaterialProduceReportPageQueryReq> getExportApi() {
        return inspectionReportFeign;
    }
}
