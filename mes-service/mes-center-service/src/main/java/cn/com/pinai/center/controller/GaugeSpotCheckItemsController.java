package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeSpotCheckItemsAddReq;
import cn.com.pinai.center.bean.api.req.GaugeSpotCheckItemsPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepItemsAddReq;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepItemsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeSpotCheckItemsOutput;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepItemsOutput;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.center.converter.GaugeSpotCheckItemsConverter;
import cn.com.pinai.center.service.GaugeSpotCheckItemsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 治具点检项 前端控制器
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeSpotCheckItems")
@Api(tags = "治具点检项管理")
public class GaugeSpotCheckItemsController {

    @Resource
    private GaugeSpotCheckItemsService gaugeSpotCheckItemsService;

    @Resource
    private GaugeSpotCheckItemsConverter gaugeSpotCheckItemsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated GaugeSpotCheckItemsAddReq gaugeSpotCheckItemsAddReq) {
        GaugeSpotCheckItemsEntity gaugeSpotCheckItemsEntity = gaugeSpotCheckItemsConverter.gaugeSpotCheckItemsDOAddToEntity(gaugeSpotCheckItemsAddReq);
        gaugeSpotCheckItemsService.add(gaugeSpotCheckItemsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> delete(@RequestParam("id") int id) {
        return Response.ok(gaugeSpotCheckItemsService.delete(id));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeSpotCheckItemsOutput>> pageQuery(@RequestBody @Validated GaugeSpotCheckItemsPageQueryReq gaugeSpotCheckItemsPageQueryReq) {
        GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity = gaugeSpotCheckItemsConverter.gaugeSpotCheckItemsDOQueryToEntity(gaugeSpotCheckItemsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeSpotCheckItemsPageQueryReq.getPageIndex(), gaugeSpotCheckItemsPageQueryReq.getPageSize());
        PageResult<GaugeSpotCheckItemsEntity> pageResult = gaugeSpotCheckItemsService.pageQuery(gaugeSpotCheckItemsQueryEntity, pageQueryEntity);
        PageResult<GaugeSpotCheckItemsOutput> result = gaugeSpotCheckItemsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "获取所有治具点检项")
    @GetMapping(value = "listAll")
    public Response<List<GaugeSpotCheckItemsEntity>> listAll() {
        return Response.ok(gaugeSpotCheckItemsService.listAll());
    }
}