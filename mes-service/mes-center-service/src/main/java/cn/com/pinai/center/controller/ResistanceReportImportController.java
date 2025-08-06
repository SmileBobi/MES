package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.bean.entity.ResistanceReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.service.ResistanceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportResistanceReport;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.com.pinai.user.feign.ExcelImportResistanceReportFeign;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author sw
 * @date 2021/12/20 16:23
 */
@RestController
@RequestMapping("/center/resistanceReport")
@Api(tags = "电阻报工")
@Slf4j
public class ResistanceReportImportController implements ExcelImportResistanceReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private ResistanceReportService resistanceReportService;

    @Override
    public Response importSingleData(ExcelImportResistanceReport data) {
        ResistanceReceiveDataEntity receiveDataEntity = materialProduceReportConverter.ResistanceImportDataToEntity(data);
        receiveDataEntity.setResistanceList(receiveDataEntity.getResistanceListData());
        resistanceReportService.resistanceReport(receiveDataEntity);
        return Response.OK_VOID;
    }
}
