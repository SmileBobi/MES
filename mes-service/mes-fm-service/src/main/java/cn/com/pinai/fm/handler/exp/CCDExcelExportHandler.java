package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.CCDReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CCDReportOutInfo;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmExportApi;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.CCD_REPORT_EXPORT)
public class CCDExcelExportHandler implements ExcelExportHandler<CCDReportOutInfo, MaterialProduceReportPageQueryReq> {

    @Resource
    private CCDReportFeign ccdReportFeign;

    @Override
    public Class<CCDReportOutInfo> getHeadClass() {
        return CCDReportOutInfo.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "CCD报工列表";
    }

    @Override
    public FmExportApi<CCDReportOutInfo, MaterialProduceReportPageQueryReq> getExportApi() {
        return ccdReportFeign;
    }
}
