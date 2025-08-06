package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.ProductLaserReportEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportLaserReport;
import cn.com.pinai.user.feign.ExcelImportLaserReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/laserReport")
@Api(tags = "焊接报工")
public class LaserReportImportController implements ExcelImportLaserReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportLaserReport data) {
        ProductLaserReportEntity laserReportEntity = materialProduceReportConverter.laserReportImportToEntity(data);
        return materialProduceReportService.laserReport(laserReportEntity);
    }
}
