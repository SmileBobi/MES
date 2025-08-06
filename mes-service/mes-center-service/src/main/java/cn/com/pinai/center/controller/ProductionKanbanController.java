package cn.com.pinai.center.controller;


import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.ProductionKanbanAddReq;
import cn.com.pinai.center.bean.api.req.ProductionKanbanEditReq;
import cn.com.pinai.center.service.ProductionKanbanService;
import cn.com.pinai.center.bean.api.req.ProductionKanbanPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionKanbanOutput;
import cn.com.pinai.center.bean.entity.ProductionKanbanEntity;
import cn.com.pinai.center.bean.entity.ProductionKanbanQueryEntity;
import cn.com.pinai.center.converter.ProductionKanbanConverter;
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
 * 生产看板配置表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-03-15 14:35:24
 */
@RestController
@RequestMapping("/kanban/production")
@Api(tags = "生产看板")
public class ProductionKanbanController {

    @Resource
    private ProductionKanbanService productionKanbanService;
    @Resource
    private ProductionKanbanConverter productionKanbanConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ProductionKanbanAddReq productionKanbanAddReq) {
        ProductionKanbanEntity productionKanbanEntity = productionKanbanConverter.productionKanbanDOAddToEntity(productionKanbanAddReq);
        productionKanbanService.add(productionKanbanEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ProductionKanbanEditReq productionKanbanEditReq) {
        ProductionKanbanEntity productionKanbanEntity = productionKanbanConverter.productionKanbanDOEditToEntity(productionKanbanEditReq);
        productionKanbanService.edit(productionKanbanEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "详情")
    @PostMapping(value = "detail")
    public Response<ProductionKanbanOutput> detail(@RequestParam("kanbanId") String kanbanId) {
        ProductionKanbanEntity kanbanEntity = productionKanbanService.detail(kanbanId);
        return Response.ok(productionKanbanConverter.entityToOut(kanbanEntity));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProductionKanbanOutput>> pageQuery(@RequestBody @Validated ProductionKanbanPageQueryReq productionKanbanPageQueryReq) {
        ProductionKanbanQueryEntity productionKanbanQueryEntity = productionKanbanConverter.productionKanbanDOQueryToEntity(productionKanbanPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(productionKanbanPageQueryReq.getPageIndex(), productionKanbanPageQueryReq.getPageSize());
        PageResult<ProductionKanbanEntity> pageResult = productionKanbanService.pageQuery(productionKanbanQueryEntity, pageQueryEntity);
        PageResult<ProductionKanbanOutput> result = productionKanbanConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}