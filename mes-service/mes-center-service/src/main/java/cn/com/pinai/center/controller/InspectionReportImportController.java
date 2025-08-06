package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.ProductInspectionReportEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportInspectionReport;
import cn.com.pinai.user.feign.ExcelImportInspectionReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/inspectionReport")
@Api(tags = "总检报工EXCEL导入")
public class InspectionReportImportController implements ExcelImportInspectionReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportInspectionReport data) {
        ProductInspectionReportEntity inspectionReportEntity = materialProduceReportConverter.inspectionReportImportToEntity(data);
        return materialProduceReportService.inspectionReport(inspectionReportEntity);
    }
}
