package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.converter.BlisterBoxReportConverter;
import cn.com.pinai.center.service.BlisterBoxReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportBlisterBoxReport;
import cn.com.pinai.user.feign.ExcelImportBlisterBoxReportFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 吸塑盒报工表 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2023-06-20 08:47:25
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/blisterBoxImport")
// TODO:定义API
@Api(tags = "吸塑盒导入")
public class BlisterBoxImportController implements ExcelImportBlisterBoxReportFeign {

    @Resource
    private BlisterBoxReportConverter blisterBoxReportConverter;

    @Resource
    private BlisterBoxReportService blisterBoxReportService;

    @Override
    public Response importSingleData(ExcelImportBlisterBoxReport data) {
        BlisterBoxReportEntity blisterBoxReportEntity = blisterBoxReportConverter.blisterBoxImportToEntity(data);
        blisterBoxReportService.add(blisterBoxReportEntity);
        return Response.OK_VOID;
    }
}