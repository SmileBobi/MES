package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.GaugeMaintenanceItemsAddReq;
import cn.com.pinai.center.bean.api.req.GaugeMaintenanceItemsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeMaintenanceItemsOutput;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsQueryEntity;
import cn.com.pinai.center.converter.GaugeMaintenanceItemsConverter;
import cn.com.pinai.center.service.GaugeMaintenanceItemsService;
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
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeMaintenanceItems")
@Api(tags = "治具维修项管理")
public class GaugeMaintenanceItemsController {

    @Resource
    private GaugeMaintenanceItemsService gaugeMaintenanceItemsService;

    @Resource
    private GaugeMaintenanceItemsConverter gaugeMaintenanceItemsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated GaugeMaintenanceItemsAddReq gaugeMaintenanceItemsAddReq) {
        GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity = gaugeMaintenanceItemsConverter.gaugeMaintenanceItemsDOAddToEntity(gaugeMaintenanceItemsAddReq);
        gaugeMaintenanceItemsService.add(gaugeMaintenanceItemsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") int id) {
        return Response.ok(gaugeMaintenanceItemsService.delete(id));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeMaintenanceItemsOutput>> pageQuery(@RequestBody @Validated GaugeMaintenanceItemsPageQueryReq gaugeMaintenanceItemsPageQueryReq) {
        GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity = gaugeMaintenanceItemsConverter.gaugeMaintenanceItemsDOQueryToEntity(gaugeMaintenanceItemsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugeMaintenanceItemsPageQueryReq.getPageIndex(), gaugeMaintenanceItemsPageQueryReq.getPageSize());
        PageResult<GaugeMaintenanceItemsEntity> pageResult = gaugeMaintenanceItemsService.pageQuery(gaugeMaintenanceItemsQueryEntity, pageQueryEntity);
        PageResult<GaugeMaintenanceItemsOutput> result = gaugeMaintenanceItemsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "获取所有治具维修项")
    @GetMapping(value = "listAll")
    public Response<List<GaugeMaintenanceItemsEntity>> listAll() {
        return Response.ok(gaugeMaintenanceItemsService.listAll());
    }
}