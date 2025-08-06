package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.SoldPadInspectionReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportSolderPadInspectionReport;
import cn.com.pinai.user.feign.ExcelImportSolderPadInspectionReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/solderPadInspection")
@Api(tags = "焊盘检验报工导入")
public class SolderPadInspectionImportController implements ExcelImportSolderPadInspectionReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportSolderPadInspectionReport data) {
        SoldPadInspectionReceiveDataEntity entity = materialProduceReportConverter.solderPadImportDataToEntity(data);
        entity.setReportCount(1);
        return materialProduceReportService.solderPadReport(entity);
    }
}
