package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeAcceptAddReq;
import cn.com.pinai.center.bean.api.req.GaugeAcceptPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeAddReq;
import cn.com.pinai.center.bean.api.req.GaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeAcceptOutput;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.converter.GaugeAcceptConverter;
import cn.com.pinai.center.converter.GaugeReviewConverter;
import cn.com.pinai.center.service.GaugeAcceptService;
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
 * 前端控制器
 * </p>
 *
 * @author junhe
 * @since 2022-03-05 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeAccept")
@Api(tags = "治具验收记录")
public class GaugeAcceptController {

    @Resource
    private GaugeAcceptService gaugeAcceptService;

    @Resource
    private GaugeAcceptConverter gaugeAcceptConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "验收")
    public Response add(@RequestBody @Validated GaugeAcceptAddReq gaugeAcceptAddReq) {
        GaugeAcceptAddEntity gaugeAcceptAddEntity = gaugeAcceptConverter.gaugeDOAddToEntity(gaugeAcceptAddReq);
        gaugeAcceptService.add(gaugeAcceptAddEntity);
        return Response.OK_VOID;
    }


    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeAcceptOutput>> pageQuery(@RequestBody @Validated GaugeAcceptPageQueryReq gaugeAcceptPageQueryReq) {
        GaugeAcceptQueryEntity gaugeAcceptQueryEntity = gaugeAcceptConverter.gaugeAcceptDOQueryToEntity(gaugeAcceptPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeAcceptPageQueryReq.getPageIndex(), gaugeAcceptPageQueryReq.getPageSize());
        PageResult<GaugeAcceptEntity> pageResult = gaugeAcceptService.pageQuery(gaugeAcceptQueryEntity, pageQueryEntity);
        PageResult<GaugeAcceptOutput> result = gaugeAcceptConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @PostMapping(value = "getLastGaugeAcceptByGaugeCode")
    @LogAnnotation
    @ApiOperation(value = "根据治具编码获取最新治具验收记录")
    public Response<GaugeAcceptEntity> getLastGaugeAcceptByGaugeCode(@RequestParam("gaugeCode") String gaugeCode) {
        List<GaugeAcceptEntity> gaugeAcceptEntities = gaugeAcceptService.getLastGaugeAcceptByGaugeCode(gaugeCode);
        Assert.notEmpty(gaugeAcceptEntities, GaugeResponseCode.GAUGE_ACCEPT_NOT_EXISTED);
        GaugeAcceptEntity gaugeAcceptEntity = gaugeAcceptEntities.get(0);
        return Response.ok(gaugeAcceptEntity);
    }


}