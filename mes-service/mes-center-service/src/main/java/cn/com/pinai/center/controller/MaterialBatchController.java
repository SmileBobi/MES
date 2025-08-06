package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.api.resp.MaterialBatchOutput;
import cn.com.pinai.center.bean.entity.MaterialBatchEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchSwitchEntity;
import cn.com.pinai.center.converter.MaterialBatchConverter;
import cn.com.pinai.center.service.MaterialBatchService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;

/**
 * <p>
 * 物料产品批次表 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/materialBatch")
// TODO:定义API
@Api(tags = "物料产品批次管理")
public class MaterialBatchController {

    @Resource
    private MaterialBatchService materialBatchService;
    @Resource
    private MaterialBatchConverter materialBatchConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated MaterialBatchAddReq materialBatchAddReq) {
        MaterialBatchEntity materialBatchEntity = materialBatchConverter.materialBatchDOAddToEntity
                (materialBatchAddReq);
        materialBatchService.add(materialBatchEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated MaterialBatchEditReq materialBatchEditReq) {
        MaterialBatchEntity materialBatchEntity = materialBatchConverter.materialBatchDOEditToEntity(materialBatchEditReq);
        materialBatchService.edit(materialBatchEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<MaterialBatchOutput>> pageQuery(@RequestBody @Validated MaterialBatchPageQueryReq
                                                                       materialBatchPageQueryReq) {
        MaterialBatchQueryEntity materialBatchQueryEntity = materialBatchConverter.materialBatchDOQueryToEntity(materialBatchPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialBatchPageQueryReq.getPageIndex(), materialBatchPageQueryReq.getPageSize());
        PageResult<MaterialBatchEntity> pageResult = materialBatchService.pageQuery(materialBatchQueryEntity,
                pageQueryEntity);
        PageResult<MaterialBatchOutput> result = materialBatchConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam("materialBatchId") Integer materialBatchId) {
        materialBatchService.delete(materialBatchId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "产品批次数详情")
    @PostMapping(value = "getByMaterialCode")
    public Response<MaterialBatchCacheOutput> getByMaterialCode(@RequestBody @Validated MaterialBatchQueryReq materialBatchQueryReq) {
        return Response.ok(materialBatchService.getByMaterialCode(materialBatchQueryReq.getEquipment(), materialBatchQueryReq.getMaterialCode()));
    }

    @ApiOperation(value = "切换批次")
    @PostMapping(value = "switchTcoLot")
    @LogAnnotation
    public Response<MaterialBatchCacheOutput> switchTcoLot(@RequestBody @Validated MaterialBatchSwitchReq materialBatchSwitchReq) {
        MaterialBatchSwitchEntity materialBatchSwitchEntity = materialBatchConverter.switchReqToEntity(materialBatchSwitchReq);
        return Response.ok(materialBatchService.switchTcoLot(materialBatchSwitchEntity));
    }


    @ApiOperation(value = "根据物料获取产品批次数详情")
    @PostMapping(value = "getOneByMaterialCode")
    public Response<MaterialBatchEntity> getOneByMaterialCode(@RequestParam(value = "materialCode") @NotBlank(message = "物料编码不能为空") String materialCode) {
        return Response.ok(materialBatchService.getOneByCode(materialCode));
    }
}