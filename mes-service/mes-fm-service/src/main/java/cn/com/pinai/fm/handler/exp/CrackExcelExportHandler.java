package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.CrackReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CrackReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.CRACK_REPORT_EXPORT)
public class CrackExcelExportHandler implements ExcelExportHandler<CrackReportOutInfo, MaterialProduceReportPageQueryReq> {

    @Resource
    private CrackReportFeign crackReportFeign;

    @Override
    public Class<CrackReportOutInfo> getHeadClass() {
        return CrackReportOutInfo.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "开裂检测报工列表";
    }

    @Override
    public FmExportApi<CrackReportOutInfo, MaterialProduceReportPageQueryReq> getExportApi() {
        return crackReportFeign;
    }
}
