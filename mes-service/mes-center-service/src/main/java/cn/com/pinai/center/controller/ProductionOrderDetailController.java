package cn.com.pinai.center.controller;


import cn.com.pinai.core.annotation.LogAnnotation;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.ProductionOrderDetailAddReq;
import cn.com.pinai.center.bean.api.req.ProductionOrderDetailEditReq;
import cn.com.pinai.center.service.ProductionOrderDetailService;
import cn.com.pinai.center.bean.api.req.ProductionOrderDetailPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionOrderDetailOutput;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailQueryEntity;
import cn.com.pinai.center.converter.ProductionOrderDetailConverter;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 订单产品明细表 前端控制器
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
@RestController
@RequestMapping("productionOrderDetail")
@Api(tags = "订单明细")
public class ProductionOrderDetailController {

    @Resource
    private ProductionOrderDetailService productionOrderDetailService;
    @Resource
    private ProductionOrderDetailConverter productionOrderDetailConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated ProductionOrderDetailAddReq productionOrderDetailAddReq) {
        ProductionOrderDetailEntity productionOrderDetailEntity = productionOrderDetailConverter.productionOrderDetailDOAddToEntity(productionOrderDetailAddReq);
        productionOrderDetailService.add(productionOrderDetailEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "获取当前物料的过站数量")
    @PostMapping(value = "getPassingNumber")
    public Response<Integer> getPassingNumber(@RequestParam("orderId") String orderId, @RequestParam("equipmentId") String equipmentId) {
        return Response.ok(productionOrderDetailService.getPassingNumber(orderId, equipmentId));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated ProductionOrderDetailEditReq productionOrderDetailEditReq) {
        ProductionOrderDetailEntity productionOrderDetailEntity = productionOrderDetailConverter.productionOrderDetailDOEditToEntity(productionOrderDetailEditReq);
        productionOrderDetailService.edit(productionOrderDetailEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProductionOrderDetailOutput>> pageQuery(@RequestBody @Validated ProductionOrderDetailPageQueryReq productionOrderDetailPageQueryReq) {
        ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity = productionOrderDetailConverter.productionOrderDetailDOQueryToEntity(productionOrderDetailPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(productionOrderDetailPageQueryReq.getPageIndex(), productionOrderDetailPageQueryReq.getPageSize());
        PageResult<ProductionOrderDetailEntity> pageResult = productionOrderDetailService.pageQuery(productionOrderDetailQueryEntity, pageQueryEntity);
        PageResult<ProductionOrderDetailOutput> result = productionOrderDetailConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "获取当前物料的过站数量")
    @PostMapping(value = "getPassingNumById")
    public Response<Integer> getPassingNumById(@RequestParam("id") String id) {
        return Response.ok(productionOrderDetailService.getPassingNumById(id));
    }
}