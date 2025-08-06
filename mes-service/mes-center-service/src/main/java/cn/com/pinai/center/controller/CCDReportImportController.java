package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.CCDReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.CCDReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportCCDReport;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.com.pinai.user.feign.ExcelImportCCDReportFeign;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author sw
 * @date 2022/9/01 16:23
 */
@RestController
@RequestMapping("/center/CCDReport")
@Slf4j
@Api(tags = "CCD报工")
public class CCDReportImportController implements ExcelImportCCDReportFeign {
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private CCDReportService ccdReportService;

    @Override
    public Response importSingleData(ExcelImportCCDReport data) {
        CCDReceiveDataEntity entity =  materialProduceReportConverter.CCDImportDataToCCDEntity(data);
        return ccdReportService.CCDReport(entity);
    }
}
