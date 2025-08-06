package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ProductionOrderQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionOrderOutInfo;
import cn.com.pinai.center.bean.api.resp.ProductionOrderPlanOutInfo;
import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderImportEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderPlanEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderQueryEntity;
import cn.com.pinai.center.converter.ProductionLineOrderConverter;
import cn.com.pinai.center.enums.ProductionOrderResponseCode;
import cn.com.pinai.center.service.ProductionLineOrderServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.OrderTypeEnum;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import cn.com.pinai.user.api.excel.ExcelImportProductionLineOrder;
import cn.com.pinai.user.feign.ExcelImportProductionLineFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 生产线顺序控制器
 *
 * @author pinai
 * @date 2021/12/23
 */
@RestController
@RequestMapping("productOrder")
@Slf4j
@Api(tags = "生产订单")
public class ProductOrderController implements ExcelImportProductionLineFeign {

    @Autowired
    private ProductionLineOrderServiceI productionOrderServiceI;

    @Resource
    private ProductionLineOrderConverter productionLineOrderConverter;

    @Resource
    private BatchHelper batchHelper;

    @Override
    @ApiOperation(value = "订单导入")
    public Response importSingleData(ExcelImportProductionLineOrder data) {
        System.out.println(TokenHelper.getUserId());
        ProductionOrderImportEntity entity = productionLineOrderConverter.importDataToEntity(data);
        entity.setOrderType(OrderTypeEnum.getEnumByDesc(entity.getOrderType()).getStatus());
        return productionOrderServiceI.importSave(entity);
    }

    @ApiOperation(value = "生产订单工序明细")
    @GetMapping(value = "plan/{orderId}")
    public Response<ProductionOrderPlanOutInfo> plan(@PathVariable("orderId") String orderId) {
        ProductionOrderPlanEntity planEntity = productionOrderServiceI.orderDetailPlan(orderId);
        return Response.ok(productionLineOrderConverter.planEntityToOutInfo(planEntity));
    }

    @PostMapping("pageQuery")
    public Response pageQuery(@RequestBody ProductionOrderQueryReq req) {
        ProductionOrderQueryEntity entity = productionLineOrderConverter.pageQueryToEntity(req);
        PageResult<ProductionOrderEntity> pageResult = productionOrderServiceI.pageQuery(entity);
        return Response.ok(productionLineOrderConverter.pageEntityToPageOut(pageResult));
    }

    @PostMapping("delete")
    @LogAnnotation
    public Response delete(@RequestParam("orderId") String orderId) {
        ProductionOrderEntity entity = productionOrderServiceI.getEntityByOrderId(orderId);
        if (entity != null) {
            Assert.isTrue(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus())&& entity.getAccomplishQuantity()==0, ProductionOrderResponseCode.ORDER_CAN_NOT_DELETE, orderId);
        }
        productionOrderServiceI.delete(orderId);
        return Response.OK_VOID;
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = productionLineOrderConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.PRODUCTION_ORDER.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

    @GetMapping(value = "allOrderId")
    public Response<List<ProductionOrderOutInfo>> allOrderId() {
        return Response.ok(productionLineOrderConverter.entitiesToOutList(productionOrderServiceI.allOrderId()));
    }

    @GetMapping(value = "orderDetail")
    public Response<ProductionOrderOutInfo> orderDetail(@RequestParam("orderId") String orderId) {
        ProductionOrderEntity entity = productionOrderServiceI.getEntityByOrderId(orderId);
        return Response.ok(productionLineOrderConverter.entityToOut(entity));
    }

    @GetMapping(value = "getAllOrderId")
    @ApiOperation(value = "模糊查询生产订单")
    public Response<List<ProductionOrderOutInfo>> getAllOrderId(@RequestParam(required = false,value = "orderId") String orderId) {
        return Response.ok(productionLineOrderConverter.entitiesToOutList(productionOrderServiceI.getAllOrderId(orderId)));
    }
}
