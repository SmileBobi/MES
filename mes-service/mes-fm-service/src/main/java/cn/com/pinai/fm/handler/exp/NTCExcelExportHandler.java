package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.NTCReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.NTCReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.NTC_REPORT_EXPORT)
public class NTCExcelExportHandler implements ExcelExportHandler<NTCReportOutInfo, MaterialProduceReportPageQueryReq> {

    @Resource
    private NTCReportFeign ntcReportFeign;

    @Override
    public Class<NTCReportOutInfo> getHeadClass() {
        return NTCReportOutInfo.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "NTC报工列表";
    }

    @Override
    public FmExportApi<NTCReportOutInfo, MaterialProduceReportPageQueryReq> getExportApi() {
        return ntcReportFeign;
    }
}
