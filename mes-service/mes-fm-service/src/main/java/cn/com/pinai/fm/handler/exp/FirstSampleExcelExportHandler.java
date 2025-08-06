package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.FirstSampleReportFeign;
import cn.com.pinai.center.bean.api.req.FirstSampleReportQueryReq;
import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.FIRST_SAMPLE_REPORT_EXPORT)
public class FirstSampleExcelExportHandler implements ExcelExportHandler<FirstSampleReportOutInfo, FirstSampleReportQueryReq> {

    @Resource
    private FirstSampleReportFeign firstSampleReportFeign;

    @Override
    public Class<FirstSampleReportOutInfo> getHeadClass() {
        return FirstSampleReportOutInfo.class;
    }

    @Override
    public Class<FirstSampleReportQueryReq> getParamClass() {
        return FirstSampleReportQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "首样报告列表";
    }

    @Override
    public FmExportApi<FirstSampleReportOutInfo, FirstSampleReportQueryReq> getExportApi() {
        return firstSampleReportFeign;
    }
}
