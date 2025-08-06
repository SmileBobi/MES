package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.AppearanceReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.AppearanceReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.APPEARANCE_REPORT_EXPORT)
public class AppearanceExcelExportHandler implements ExcelExportHandler<AppearanceReportOutput, MaterialProduceReportPageQueryReq> {

    @Resource
    private AppearanceReportFeign appearanceReportFeign;

    @Override
    public Class<AppearanceReportOutput> getHeadClass() {
        return AppearanceReportOutput.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "外观总检报工列表";
    }

    @Override
    public FmExportApi<AppearanceReportOutput, MaterialProduceReportPageQueryReq> getExportApi() {
        return appearanceReportFeign;
    }
}
