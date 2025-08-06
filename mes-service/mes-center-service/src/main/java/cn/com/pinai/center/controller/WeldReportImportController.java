package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.ProductWeldReportEntity;
import cn.com.pinai.center.bean.entity.TcoLotEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.WeldReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportWeldReport;
import cn.com.pinai.user.feign.ExcelImportWeldReportFeign;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/report")
@Api(tags = "焊接报工")
public class WeldReportImportController implements ExcelImportWeldReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    public Response importSingleData(ExcelImportWeldReport data) {
        ProductWeldReportEntity weldReportEntity = materialProduceReportConverter.weldImportDataToEntity(data);
        TcoLotEntity tcoLotEntity = materialProduceReportConverter.importDataToTcoLotEntity(data);
        weldReportEntity.setTcoLot(JSON.toJSONString(tcoLotEntity));
        materialProduceReportService.weldReport(weldReportEntity);
        return Response.OK_VOID;
    }
}
