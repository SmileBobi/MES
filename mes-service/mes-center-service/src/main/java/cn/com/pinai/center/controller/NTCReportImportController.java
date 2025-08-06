package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.NTCReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.NTCReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportNTCReport;
import cn.com.pinai.user.feign.ExcelImportNTCReportFeign;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author sw
 * @date 2023/10/07 16:23
 */
@RestController
@RequestMapping("/center/NTCReport")
@Slf4j
@Api(tags = "NTC报工")
public class NTCReportImportController implements ExcelImportNTCReportFeign {
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private NTCReportService ntcReportService;

    @Override
    public Response importSingleData(ExcelImportNTCReport data) {
        NTCReceiveDataEntity entity =  materialProduceReportConverter.NTCImportDataToNTCEntity(data);
        return ntcReportService.NTCReport(entity);
    }
}
