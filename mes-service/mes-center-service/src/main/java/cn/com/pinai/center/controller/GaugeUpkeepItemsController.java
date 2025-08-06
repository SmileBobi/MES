package cn.com.pinai.center.controller;



import cn.com.pinai.center.bean.api.req.GaugeUpkeepItemsAddReq;

import cn.com.pinai.center.bean.api.req.GaugeUpkeepItemsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepItemsOutput;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.center.converter.GaugeUpkeepItemsConverter;
import cn.com.pinai.center.service.GaugeUpkeepItemsService;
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
 * 治具维修项 前端控制器
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeUpkeepItems")
@Api(tags = "治具保养管理")
public class GaugeUpkeepItemsController {

    @Resource
    private GaugeUpkeepItemsService gaugeUpkeepItemsService;

    @Resource
    private GaugeUpkeepItemsConverter gaugeUpkeepItemsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated GaugeUpkeepItemsAddReq gaugeUpkeepItemsAddReq) {
        GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity = gaugeUpkeepItemsConverter.gaugeUpkeepItemsDOAddToEntity(gaugeUpkeepItemsAddReq);
        gaugeUpkeepItemsService.add(gaugeUpkeepItemsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") int id) {
        return Response.ok(gaugeUpkeepItemsService.delete(id));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeUpkeepItemsOutput>> pageQuery(@RequestBody @Validated GaugeUpkeepItemsPageQueryReq gaugeUpkeepItemsPageQueryReq) {
        GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity = gaugeUpkeepItemsConverter.gaugeUpkeepItemsDOQueryToEntity(gaugeUpkeepItemsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeUpkeepItemsPageQueryReq.getPageIndex(), gaugeUpkeepItemsPageQueryReq.getPageSize());
        PageResult<GaugeUpkeepItemsEntity> pageResult = gaugeUpkeepItemsService.pageQuery(gaugeUpkeepItemsQueryEntity, pageQueryEntity);
        PageResult<GaugeUpkeepItemsOutput> result = gaugeUpkeepItemsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "获取所有治具保养项")
    @GetMapping(value = "listAll")
    public Response<List<GaugeUpkeepItemsEntity>> listAll() {
        return Response.ok(gaugeUpkeepItemsService.listAll());
    }
}