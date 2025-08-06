package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.PackageReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageReportOutInfo;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmExportApi;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PACKAGE_REPORT_EXPORT)
public class PackageExcelExportHandler implements ExcelExportHandler<PackageReportOutInfo, MaterialProduceReportPageQueryReq> {

    @Resource
    private PackageReportFeign packageReportFeign;

    @Override
    public Class<PackageReportOutInfo> getHeadClass() {
        return PackageReportOutInfo.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "包装报工列表";
    }

    @Override
    public FmExportApi<PackageReportOutInfo, MaterialProduceReportPageQueryReq> getExportApi() {
        return packageReportFeign;
    }
}
