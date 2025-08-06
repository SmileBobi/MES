package cn.com.pinai.center.controller;


import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepAddReq;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepEditReq;
import cn.com.pinai.center.service.GaugeUpkeepService;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepOutput;
import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.center.converter.GaugeUpkeepConverter;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
@RestController
@RequestMapping("/center/gaugeUpkeep")
@Api(tags = "治具保养记录")
public class GaugeUpkeepController {

    @Resource
    private GaugeUpkeepService gaugeUpkeepService;
    @Resource
    private GaugeUpkeepConverter gaugeUpkeepConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated GaugeUpkeepAddReq gaugeUpkeepAddReq) {
        GaugeUpkeepEntity gaugeUpkeepEntity = gaugeUpkeepConverter.gaugeUpkeepDOAddToEntity(gaugeUpkeepAddReq);
        gaugeUpkeepService.add(gaugeUpkeepEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated GaugeUpkeepEditReq gaugeUpkeepEditReq) {
        GaugeUpkeepEntity gaugeUpkeepEntity = gaugeUpkeepConverter.gaugeUpkeepDOEditToEntity(gaugeUpkeepEditReq);
        gaugeUpkeepService.edit(gaugeUpkeepEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeUpkeepOutput>> pageQuery(@RequestBody @Validated GaugeUpkeepPageQueryReq gaugeUpkeepPageQueryReq) {
        GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity = gaugeUpkeepConverter.gaugeUpkeepDOQueryToEntity(gaugeUpkeepPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeUpkeepPageQueryReq.getPageIndex(), gaugeUpkeepPageQueryReq.getPageSize());
        PageResult<GaugeUpkeepEntity> pageResult = gaugeUpkeepService.pageQuery(gaugeUpkeepQueryEntity, pageQueryEntity);
        PageResult<GaugeUpkeepOutput> result = gaugeUpkeepConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}