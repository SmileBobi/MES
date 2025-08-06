package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.CrackDetectionReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.CrackReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportCrackReport;
import cn.com.pinai.user.feign.ExcelImportCrackReportFeign;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author sw
 * @date 2023/08/24 16:23
 */
@RestController
@RequestMapping("/center/crackReport")
@Slf4j
@Api(tags = "开裂检测报工")
public class CrackReportImportController implements ExcelImportCrackReportFeign {
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private CrackReportService crackReportService;

//    @Override
//    public Response importSingleData(ExcelImportCrackReport data) {
//        CrackReceiveDataEntity entity =  materialProduceReportConverter.crackImportDataToEntity(data);
//        return crackReportService.crackReport(entity);
//    }

    @Override
    public Response importSingleData(ExcelImportCrackReport data) {
        CrackDetectionReceiveDataEntity entity = materialProduceReportConverter.crackDetectionImportDataToEntity(data);
        entity.setReportCount(1);
        return crackReportService.crackNewReport(entity);
    }
}
