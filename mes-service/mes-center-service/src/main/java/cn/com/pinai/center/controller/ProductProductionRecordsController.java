package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.ProductProductionRecordsQueryReq;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.ProductProductionRecordsAddReq;
import cn.com.pinai.center.bean.api.req.ProductProductionRecordsEditReq;
import cn.com.pinai.center.service.ProductProductionRecordsService;
import cn.com.pinai.center.bean.api.req.ProductProductionRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductProductionRecordsOutput;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsEntity;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsQueryEntity;
import cn.com.pinai.center.converter.ProductProductionRecordsConverter;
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
 * 产品生产记录表 前端控制器
 * </p>
 *
 * @author qek
 * @since 2022-03-15 14:23:26
 */
@RestController
@RequestMapping("productionRecords")
@Api(tags = "产品生产记录表")
public class ProductProductionRecordsController {

    @Resource
    private ProductProductionRecordsService productProductionRecordsService;
    @Resource
    private ProductProductionRecordsConverter productProductionRecordsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ProductProductionRecordsAddReq productProductionRecordsAddReq) {
        ProductProductionRecordsEntity productProductionRecordsEntity = productProductionRecordsConverter.productProductionRecordsDOAddToEntity
                (productProductionRecordsAddReq);
        productProductionRecordsService.add(productProductionRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ProductProductionRecordsEditReq productProductionRecordsEditReq) {
        ProductProductionRecordsEntity productProductionRecordsEntity = productProductionRecordsConverter.productProductionRecordsDOEditToEntity(productProductionRecordsEditReq);
        productProductionRecordsService.edit(productProductionRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProductProductionRecordsOutput>> pageQuery(@RequestBody @Validated ProductProductionRecordsPageQueryReq
                                                                                  productProductionRecordsPageQueryReq) {
        ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity = productProductionRecordsConverter.productProductionRecordsDOQueryToEntity(productProductionRecordsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(productProductionRecordsPageQueryReq.getPageIndex(), productProductionRecordsPageQueryReq.getPageSize());
        PageResult<ProductProductionRecordsEntity> pageResult = productProductionRecordsService.pageQuery(productProductionRecordsQueryEntity,
                pageQueryEntity);
        PageResult<ProductProductionRecordsOutput> result = productProductionRecordsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询数量")
    @PostMapping(value = "count")
    public Response<Long> count(@RequestBody ProductProductionRecordsQueryReq productProductionRecordsQueryReq) {
        ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity = productProductionRecordsConverter.productProductionRecordsQueryReqToEntity(productProductionRecordsQueryReq);
        return Response.ok(productProductionRecordsService.count(productProductionRecordsQueryEntity));
    }

}