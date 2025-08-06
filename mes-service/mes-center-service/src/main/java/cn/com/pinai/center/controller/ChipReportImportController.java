package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.ChipReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.ChipReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportChipReport;
import cn.com.pinai.user.feign.ExcelImportChipReportFeign;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author sw
 * @date 2023/10/12 16:23
 */
@RestController
@RequestMapping("/center/ChipReport")
@Slf4j
@Api(tags = "开胶报工")
public class ChipReportImportController implements ExcelImportChipReportFeign {
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private ChipReportService chipReportService;

    @Override
    public Response importSingleData(ExcelImportChipReport data) {
        ChipReceiveDataEntity entity =  materialProduceReportConverter.ChipImportDataToChipEntity(data);
        return chipReportService.ChipReport(entity);
    }
}
