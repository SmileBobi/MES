package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ProductionLineAddTypeReq;
import cn.com.pinai.center.bean.api.req.ProductionLineEditReq;
import cn.com.pinai.center.bean.api.req.ProductionLineQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionLineOutInfo;
import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.ProductionLineQueryEntity;
import cn.com.pinai.center.converter.ProductionLineConverter;
import cn.com.pinai.center.service.ProductionLineServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 机器类型的控制器
 *
 * @author pinai
 * @date 2021/12/21
 */
@RestController
@RequestMapping(value = "productionLine")
@Slf4j
@Api(tags = "生产线")
public class ProductionLineController {

    @Autowired
    private ProductionLineServiceI productionLineServiceI;

    @Resource
    private ProductionLineConverter productionLineConverter;

    @Resource
    private BatchHelper batchHelper;

    @PostMapping(value = "add")
    @LogAnnotation
    public Response<ProductionLineOutInfo> add(@Validated @RequestBody ProductionLineAddTypeReq req) {
        ProductionLineEntity entity = productionLineConverter.addReqToEntity(req);
        entity = productionLineServiceI.add(entity);
        return Response.ok(productionLineConverter.entityToOut(entity));
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@Validated @RequestBody ProductionLineEditReq req) {
        ProductionLineEntity entity = productionLineConverter.editReqToEntity(req);
        productionLineServiceI.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam("productionLineId") String productionLineId) {
        productionLineServiceI.delete(productionLineId);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProductionLineOutInfo>> pageQuery(@Validated @RequestBody ProductionLineQueryReq req) {
        ProductionLineQueryEntity entity = productionLineConverter.queryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<ProductionLineEntity> pageResult = productionLineServiceI.pageQuery(entity, pageQueryEntity);
        PageResult<ProductionLineOutInfo> page = productionLineConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @GetMapping(value = "allProductionLine")
    public Response<List<ProductionLineOutInfo>> allProductionLine() {
        return Response.ok(productionLineConverter.entitiesToOutList(productionLineServiceI.allProductionLine()));
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = productionLineConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.PRODUCTION_LINE.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

    @PostMapping(value = "listAvailableByMachineType")
    @ApiOperation(value = "根据机种获取所有可用产线")
    public Response<List<ProductionLineOutInfo>> listAvailableByMachineType(@RequestParam("machineTypeId") String machineTypeId) {
        List<ProductionLineEntity> productionLineEntities = productionLineServiceI.listAvailableByMachineType(machineTypeId);
        return Response.ok(productionLineConverter.entitiesToOutList(productionLineEntities));
    }

}
