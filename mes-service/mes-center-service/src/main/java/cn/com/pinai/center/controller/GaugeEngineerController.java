package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeAcceptPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeEngineerPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeAcceptOutput;
import cn.com.pinai.center.bean.api.resp.GaugeEngineerOutput;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.converter.GaugeAcceptConverter;
import cn.com.pinai.center.converter.GaugeEngineerConverter;
import cn.com.pinai.center.converter.GaugeReviewConverter;
import cn.com.pinai.center.service.GaugeEngineerService;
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
@RequestMapping("/center/gaugeEngineer")
@Api(tags = "治具试做工程记录")
public class GaugeEngineerController {

    @Resource
    private GaugeEngineerService gaugeEngineerService;

    @Resource
    private GaugeEngineerConverter gaugeEngineerConverter;



    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeEngineerOutput>> pageQuery(@RequestBody @Validated GaugeEngineerPageQueryReq gaugeEngineerPageQueryReq) {
        GaugeEngineerQueryEntity GaugeEngineerQueryEntity = gaugeEngineerConverter.gaugeEngineerDOQueryToEntity(gaugeEngineerPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeEngineerPageQueryReq.getPageIndex(), gaugeEngineerPageQueryReq.getPageSize());
        PageResult<GaugeEngineerEntity> pageResult = gaugeEngineerService.pageQuery(GaugeEngineerQueryEntity, pageQueryEntity);
        PageResult<GaugeEngineerOutput> result = gaugeEngineerConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }


    @PostMapping(value = "getLastGaugeEngineerByGaugeCode")
    @LogAnnotation
    @ApiOperation(value = "根据治具编码获取最新治具试做工程记录")
    public Response<GaugeEngineerEntity> getLastGaugeEngineerByGaugeCode(@RequestParam("gaugeCode") String gaugeCode) {
        List<GaugeEngineerEntity> gaugeEngineerEntities = gaugeEngineerService.getLastGaugeEngineerByGaugeCode(gaugeCode);
        Assert.notEmpty(gaugeEngineerEntities, GaugeResponseCode.GAUGE_ENGINEER_NOT_EXISTED);
        GaugeEngineerEntity gaugeEngineerEntity = gaugeEngineerEntities.get(0);
        return Response.ok(gaugeEngineerEntity);
    }


}