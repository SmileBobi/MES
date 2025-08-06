package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepOutput;
import cn.com.pinai.center.bean.api.resp.TcoGaugeUpkeepOutput;
import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepQueryEntity;
import cn.com.pinai.center.converter.GaugeUpkeepConverter;
import cn.com.pinai.center.converter.TcoGaugeUpkeepConverter;
import cn.com.pinai.center.service.GaugeUpkeepService;
import cn.com.pinai.center.service.TcoGaugeUpkeepService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
@RequestMapping("/center/tcoGaugeUpkeep")
@Api(tags = "tco内部治具保养记录")
public class TcoGaugeUpkeepController {

    @Resource
    private TcoGaugeUpkeepService tcoGaugeUpkeepService;
    @Resource
    private TcoGaugeUpkeepConverter tcoGaugeUpkeepConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated TcoGaugeUpkeepAddReq gaugeUpkeepAddReq) {
        TcoGaugeUpkeepEntity gaugeUpkeepEntity = tcoGaugeUpkeepConverter.gaugeUpkeepDOAddToEntity(gaugeUpkeepAddReq);
        tcoGaugeUpkeepService.add(gaugeUpkeepEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated TcoGaugeUpkeepEditReq gaugeUpkeepEditReq) {
        TcoGaugeUpkeepEntity gaugeUpkeepEntity = tcoGaugeUpkeepConverter.gaugeUpkeepDOEditToEntity(gaugeUpkeepEditReq);
        tcoGaugeUpkeepService.edit(gaugeUpkeepEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<TcoGaugeUpkeepOutput>> pageQuery(@RequestBody @Validated TcoGaugeUpkeepPageQueryReq gaugeUpkeepPageQueryReq) {
        TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity = tcoGaugeUpkeepConverter.gaugeUpkeepDOQueryToEntity(gaugeUpkeepPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeUpkeepPageQueryReq.getPageIndex(), gaugeUpkeepPageQueryReq.getPageSize());
        PageResult<TcoGaugeUpkeepEntity> pageResult = tcoGaugeUpkeepService.pageQuery(gaugeUpkeepQueryEntity, pageQueryEntity);
        PageResult<TcoGaugeUpkeepOutput> result = tcoGaugeUpkeepConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}