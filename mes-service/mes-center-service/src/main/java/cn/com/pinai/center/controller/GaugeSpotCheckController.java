package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeSpotCheckRecordsOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.converter.GaugeSpotCheckRecordsConverter;
import cn.com.pinai.center.converter.GaugeSpotCheckScanConverter;
import cn.com.pinai.center.service.GaugeSpotCheckRecordsService;
import cn.com.pinai.center.service.GaugeSpotCheckScanService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 治具点检 前端控制器
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeSpotCheck")
@Api(tags = "PDA治具点检")
public class GaugeSpotCheckController {

    @Resource
    private GaugeSpotCheckScanService gaugeSpotCheckScanService;

    @Resource
    private GaugeSpotCheckRecordsService gaugeSpotCheckRecordsService;

    @Resource
    private GaugeSpotCheckScanConverter gaugeSpotCheckScanConverter;


    @Resource
    private GaugeSpotCheckRecordsConverter gaugeSpotCheckRecordsConverter;

    @ApiOperation(value = "日点检开始扫描")
    @PostMapping(value = "startDayScan")
    public Response<List<String>> startDayScan(@RequestBody @Validated GaugeSpotCheckScanReq gaugeSpotCheckScanReq) {
        GaugeSpotCheckScanEntity gaugeSpotCheckScanEntity = gaugeSpotCheckScanConverter.gaugeSpotCheckDOScanToEntity(gaugeSpotCheckScanReq);
        List<String> gaugeCodes = gaugeSpotCheckScanService.dayScan(gaugeSpotCheckScanEntity);
        return Response.ok(gaugeCodes);
    }

    @ApiOperation(value = "月点检开始扫描")
    @PostMapping(value = "startMonthScan")
    public Response startMonthScan(@RequestBody @Validated GaugeSpotCheckScanReq gaugeSpotCheckScanReq) {
        GaugeSpotCheckScanEntity gaugeSpotCheckScanEntity = gaugeSpotCheckScanConverter.gaugeSpotCheckDOScanToEntity(gaugeSpotCheckScanReq);
        List<String> gaugeCodes = gaugeSpotCheckScanService.monthScan(gaugeSpotCheckScanEntity);
        return Response.ok(gaugeCodes);
    }

    @ApiOperation(value = "点检停止扫描")
    @PostMapping(value = "endScan")
    public Response endScan(@RequestBody @Validated GaugeSpotCheckEndScanReq gaugeSpotCheckEndScanReq) {
        GaugeSpotCheckEndScanEntity gaugeSpotCheckEndScanEntity = gaugeSpotCheckScanConverter.gaugeSpotCheckDOEndScanToEntity(gaugeSpotCheckEndScanReq);
        gaugeSpotCheckScanService.endScan(gaugeSpotCheckEndScanEntity);
        return Response.OK_VOID;
    }


    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeSpotCheckRecordsOutput>> pageQuery(@RequestBody @Validated GaugeSpotCheckPageQueryReq gaugeSpotCheckPageQueryReq) {
        GaugeSpotCheckQueryEntity GaugeSpotCheckQueryEntity = gaugeSpotCheckRecordsConverter.gaugeSpotCheckDOQueryToEntity(gaugeSpotCheckPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeSpotCheckPageQueryReq.getPageIndex(), gaugeSpotCheckPageQueryReq.getPageSize());
        PageResult<GaugeSpotCheckRecordsEntity> pageResult = gaugeSpotCheckRecordsService.pageQuery(GaugeSpotCheckQueryEntity, pageQueryEntity);
        PageResult<GaugeSpotCheckRecordsOutput> result = gaugeSpotCheckRecordsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }


    @PostMapping(value = "getLastGaugeSpotCheckByGaugeCode")
    @LogAnnotation
    @ApiOperation(value = "根据治具编码获取最新点检记录")
    public Response<GaugeSpotCheckRecordsEntity> getLastGaugeSpotCheckByGaugeCode(@RequestParam("gaugeCode") String gaugeCode) {
        List<GaugeSpotCheckRecordsEntity> GaugeSpotCheckRecordsEntities = gaugeSpotCheckScanService.getLastGaugeSpotCheckByGaugeCode(gaugeCode);
        Assert.notEmpty(GaugeSpotCheckRecordsEntities, GaugeResponseCode.GAUGE_ENGINEER_NOT_EXISTED);
        GaugeSpotCheckRecordsEntity gaugeSpotCheckRecordsEntity = GaugeSpotCheckRecordsEntities.get(0);
        return Response.ok(gaugeSpotCheckRecordsEntity);
    }

}