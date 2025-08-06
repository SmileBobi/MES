package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.ProductAppearanceReportEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportAppearanceReport;
import cn.com.pinai.user.feign.ExcelImportAppearanceReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/appearanceReport")
@Api(tags = "外观总检报工EXCEL导入")
public class AppearanceReportImportController implements ExcelImportAppearanceReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportAppearanceReport data) {
        ProductAppearanceReportEntity appearanceReportEntity = materialProduceReportConverter.appearanceReportImportToEntity(data);
        return materialProduceReportService.appearanceReport(appearanceReportEntity);
    }
}
