package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.PressFitReportEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportPressFitReport;
import cn.com.pinai.user.feign.ExcelImportPressFitReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/pressFit")
@Api(tags = "压合报工导入")
public class PressFitReportImportController implements ExcelImportPressFitReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportPressFitReport data) {
        PressFitReportEntity pressFitReportEntity = materialProduceReportConverter.pressReportImportToEntity(data);
        return materialProduceReportService.pressFitReport(pressFitReportEntity);
    }
}
