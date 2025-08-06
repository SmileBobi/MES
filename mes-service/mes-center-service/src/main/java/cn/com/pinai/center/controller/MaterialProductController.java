package cn.com.pinai.center.controller;


import cn.com.pinai.core.annotation.LogAnnotation;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.MaterialProductAddReq;
import cn.com.pinai.center.bean.api.req.MaterialProductEditReq;
import cn.com.pinai.center.service.MaterialProductService;
import cn.com.pinai.center.bean.api.req.MaterialProductPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialProductOutput;
import cn.com.pinai.center.bean.entity.MaterialProductEntity;
import cn.com.pinai.center.bean.entity.MaterialProductQueryEntity;
import cn.com.pinai.center.converter.MaterialProductConverter;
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
 * 物料产品表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 19:45:54
 */
@RestController
@RequestMapping("/center/materialProduct")
@Api(tags = "物料产品表")
public class MaterialProductController {

    @Resource
    private MaterialProductService materialProductService;
    @Resource
    private MaterialProductConverter materialProductConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated MaterialProductAddReq materialProductAddReq) {
        MaterialProductEntity materialProductEntity = materialProductConverter.materialProductDOAddToEntity(materialProductAddReq);
        materialProductService.add(materialProductEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated MaterialProductEditReq materialProductEditReq) {
        MaterialProductEntity materialProductEntity = materialProductConverter.materialProductDOEditToEntity(materialProductEditReq);
        materialProductService.edit(materialProductEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<MaterialProductOutput>> pageQuery(@RequestBody @Validated MaterialProductPageQueryReq
                                                                         materialProductPageQueryReq) {
        MaterialProductQueryEntity materialProductQueryEntity = materialProductConverter.materialProductDOQueryToEntity(materialProductPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProductPageQueryReq.getPageIndex(), materialProductPageQueryReq.getPageSize());
        PageResult<MaterialProductEntity> pageResult = materialProductService.pageQuery(materialProductQueryEntity, pageQueryEntity);
        PageResult<MaterialProductOutput> result = materialProductConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }


    @ApiOperation(value = "根据箱号查询包装箱所有产品")
    @GetMapping(value = "queryListByPackageCode")
    public Response queryListByPackageCode(@RequestParam(value = "packageCode", required = false) String packageCode) {
        return Response.ok(materialProductService.queryListByPackageCode(packageCode));
    }


}