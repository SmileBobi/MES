package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.MaterialHandleReq;
import cn.com.pinai.center.bean.api.req.MaterialQueryReq;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialImportEntity;
import cn.com.pinai.center.converter.MaterialConverter;
import cn.com.pinai.center.service.MaterialServicel;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import cn.com.pinai.user.feign.ExcelImportMaterialFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author sw
 * @date 2021/12/20 16:23
 */
@RestController
@RequestMapping("/center/material")
@Api(tags = "物料管理")
@Slf4j
public class MaterialController implements ExcelImportMaterialFeign {

    @Resource
    private MaterialServicel materialService;

    @Resource
    private MaterialConverter materialConverter;

    @Override
    public Response importSingleData(ExcelImportMaterial data) {
        MaterialImportEntity entity = materialConverter.importDataToEntity(data);
        return materialService.importSave(entity);
    }

    @ApiOperation(value = "列表查询")
    @PostMapping("pageQuery")
    @ResponseBody
    public Response<PageResult<MaterialOutInfo>> pageQuery(@RequestBody @Validated MaterialQueryReq materialQueryReq){
        return Response.ok(materialService.materialQuery(materialQueryReq));
    }

    @ApiOperation(value = "单个物料修改")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated MaterialEntity materialEntity) {
        return Response.ok(materialService.edit(materialEntity));
    }

    @ApiOperation(value = "单个物料删除")
    @GetMapping(value = "delete/{materialCode}")
    @LogAnnotation
    public Response<Boolean> deleteMaterial(@PathVariable("materialCode") String materialCode) {
        return Response.ok(materialService.removeMaterial(materialCode));
    }

    @ApiOperation(value = "根据物料编码获取详情信息")
    @GetMapping(value = "detail")
    public Response<MaterialOutInfo> detail(@RequestParam("materialCode") String materialCode) {
        MaterialEntity materialEntity = materialService.detail(materialCode);
        return Response.ok(materialConverter.entityToOut(materialEntity));
    }

    @ApiOperation(value = "物料处理（审核,反审核,删除）")
    @PostMapping(value = "handle")
    @LogAnnotation
    public Response<HandleResultOutInfo> handle(@RequestBody @Validated MaterialHandleReq materialHandleReq) {
        return Response.ok(materialService.handleMaterial(materialHandleReq));
    }

    @ApiOperation(value = "查询所有产品物料")
    @GetMapping(value = "queryAll")
    public Response<List<MaterialOutInfo>> queryAll() {
        return Response.ok(materialService.materialQueryAll());
    }

    @ApiOperation(value = "查询所有产品物料")
    @GetMapping(value = "queryAllByCode")
    public Response<List<MaterialOutInfo>> queryAllByCode(@RequestParam(value = "materialCode",required = false) String materialName) {
        return Response.ok(materialService.queryAllByCode(materialName));
    }

    @ApiOperation(value = "获取已审核的物料")
    @GetMapping(value = "listAvailable")
    public Response<List<MaterialOutInfo>> listAvailable() {
        return Response.ok(materialService.listAvailable());
    }
}
