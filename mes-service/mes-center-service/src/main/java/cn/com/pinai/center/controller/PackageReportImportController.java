package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.PackageReportEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.PackageRecordsConverter;
import cn.com.pinai.center.converter.ProductionLineOrderConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportPackageReport;
import cn.com.pinai.user.feign.ExcelImportPackageReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/report")
@Api(tags = "包装报工")
public class PackageReportImportController implements ExcelImportPackageReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportPackageReport data) {
        PackageReportEntity packageReportEntity = materialProduceReportConverter.packageImportDataToEntity(data);
        materialProduceReportService.packageReport(packageReportEntity);
        return Response.OK_VOID;
    }
}
