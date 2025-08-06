package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.PackageTransferAddReq;
import cn.com.pinai.center.bean.api.req.PackageTransferEditReq;
import cn.com.pinai.center.bean.api.req.PackageTransferPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageTransferOutput;
import cn.com.pinai.center.bean.entity.PackageReportExpandEntity;
import cn.com.pinai.center.bean.entity.PackageTransferEntity;
import cn.com.pinai.center.bean.entity.PackageTransferQueryEntity;
import cn.com.pinai.center.converter.PackageTransferConverter;
import cn.com.pinai.center.service.PackageTransferService;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
@RestController
@RequestMapping("/center/packageTransfer")
@Api(tags = "包装转移")
public class PackageTransferController {

    @Resource
    private PackageTransferService packageTransferService;

    @Resource
    private PackageTransferConverter packageTransferConverter;

    @Resource
    private BatchHelper batchHelper;

    @ApiOperation(value = "物料产品码获取报工和箱号信息")
    @PostMapping(value = "productionCodeQueryReport")
    public Response productionCodeQueryReport(@RequestParam("productionCode") String productionCode) {
        PackageReportExpandEntity reportEntity = packageTransferService.productionCodeQueryReportExpand(productionCode);
        return Response.ok(packageTransferConverter.reportExpandEntityToOutPut(reportEntity));
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated PackageTransferAddReq packageTransferAddReq) {
        PackageTransferEntity packageTransferEntity = packageTransferConverter.packageTransferDOAddToEntity(packageTransferAddReq);
        packageTransferService.add(packageTransferEntity);
        Integer accomplishQuantity = packageTransferEntity.getAccomplishQuantity() != null ?Integer.parseInt(packageTransferEntity.getAccomplishQuantity()) + 1:1;
        return Response.ok(accomplishQuantity);
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated PackageTransferEditReq packageTransferEditReq) {
        PackageTransferEntity packageTransferEntity = packageTransferConverter.packageTransferDOEditToEntity(packageTransferEditReq);
        packageTransferService.edit(packageTransferEntity);
        return Response.OK_VOID;
    }
    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam("transferCode") String transferCode) {
        packageTransferService.delete(transferCode);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<PackageTransferOutput>> pageQuery(@RequestBody @Validated PackageTransferPageQueryReq packageTransferPageQueryReq) {
        PackageTransferQueryEntity packageTransferQueryEntity = packageTransferConverter.packageTransferDOQueryToEntity(packageTransferPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(packageTransferPageQueryReq.getPageIndex(), packageTransferPageQueryReq.getPageSize());
        PageResult<PackageTransferEntity> pageResult = packageTransferService.pageQuery(packageTransferQueryEntity, pageQueryEntity);
        PageResult<PackageTransferOutput> result = packageTransferConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    @ApiOperation(value = "批量审核处理")
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = packageTransferConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.PACKAGE_TRANSFER.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

}