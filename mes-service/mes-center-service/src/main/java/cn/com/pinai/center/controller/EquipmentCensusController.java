package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.EquipmentCensusFeign;
import cn.com.pinai.center.bean.api.req.CensusQueryReq;
import cn.com.pinai.center.bean.api.req.EquipmentNgTrendQueryReq;
import cn.com.pinai.center.bean.api.req.EquipmentOutputQueryReq;
import cn.com.pinai.center.bean.api.resp.EquipmentCensusReportOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentNgTrendOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentOutputDetailsOutInfo;
import cn.com.pinai.center.converter.EquipmentConverter;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 机器类型的控制器
 *
 * @author pinai
 * @date 2021/12/21
 */
@RestController
@RequestMapping(value = "equipment")
@Slf4j
@Api(tags = "设备管理")
public class EquipmentCensusController implements EquipmentCensusFeign {

    @Autowired
    private EquipmentServiceI equipmentService;

    @Resource
    private EquipmentConverter equipmentConverter;

    @Override
    @ApiOperation("设备良率统计")
    @PostMapping(value = "excellentRate")
    public Response<PageResult<EquipmentCensusReportOutInfo>> pageQuery(CensusQueryReq param) {
        return equipmentService.excellentRateCensus(equipmentConverter.CQReqToCensusQueryEntity(param));
    }

    @Override
    public Response<List<EquipmentCensusReportOutInfo>> queryList(CensusQueryReq param) {
        return equipmentService.excellentRateCensusList(equipmentConverter.CQReqToCensusQueryEntity(param));
    }

    @ApiOperation("设备产出明细统计")
    @PostMapping(value = "outputDetails")
    @LogAnnotation
    public Response<List<EquipmentOutputDetailsOutInfo>> outputDetailsCensus(@RequestBody @Validated EquipmentOutputQueryReq param) {
        return equipmentService.outputDetailsCensus(equipmentConverter.EOQueryReqToEOQueryEntity(param));
    }

    @ApiOperation("设备不良趋势")
    @PostMapping(value = "ngTrend")
    @LogAnnotation
    public Response<List<EquipmentNgTrendOutInfo>> ngTrendCensus(@RequestBody @Validated EquipmentNgTrendQueryReq param) {
        return equipmentService.ngTrendCensus(equipmentConverter.ENTQueryReqToENTQueryEntity(param));
    }
}
