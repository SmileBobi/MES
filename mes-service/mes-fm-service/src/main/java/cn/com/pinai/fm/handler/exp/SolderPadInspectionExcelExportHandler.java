package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.SolderPadInspectionReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SolderPadInspectionReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.SOLDER_PAD_INSPECTION_EXPORT)
public class SolderPadInspectionExcelExportHandler implements ExcelExportHandler<SolderPadInspectionReportOutput, MaterialProduceReportPageQueryReq> {

    @Resource
    private SolderPadInspectionReportFeign solderPadInspectionReportFeign;

    @Override
    public Class<SolderPadInspectionReportOutput> getHeadClass() {
        return SolderPadInspectionReportOutput.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "焊盘检验报工列表";
    }

    @Override
    public FmExportApi<SolderPadInspectionReportOutput, MaterialProduceReportPageQueryReq> getExportApi() {
        return solderPadInspectionReportFeign;
    }
}
