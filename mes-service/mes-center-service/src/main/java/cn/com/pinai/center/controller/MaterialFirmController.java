package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.MaterialFirmAddReq;
import cn.com.pinai.center.bean.api.req.MaterialFirmEditReq;
import cn.com.pinai.center.bean.api.req.MaterialFirmPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialFirmOutInfo;
import cn.com.pinai.center.bean.entity.MaterialFirmEntity;
import cn.com.pinai.center.bean.entity.MaterialFirmQueryEntity;
import cn.com.pinai.center.converter.MaterialFirmConverter;
import cn.com.pinai.center.service.MaterialFirmService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping(value = "/center/materialFirm")
@Api(tags = "料号厂商列表功能")
public class MaterialFirmController {

    @Resource
    private MaterialFirmConverter materialFirmConverter;
    @Resource
    private MaterialFirmService materialFirmService;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated MaterialFirmAddReq MaterialFirmAddReq) {
        MaterialFirmEntity materialFirmEntity = materialFirmConverter.materialFirmAddToEntity(MaterialFirmAddReq);
        return Response.ok(materialFirmService.add(materialFirmEntity));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated MaterialFirmEditReq MaterialFirmEditReq) {
        MaterialFirmEntity MaterialFirmEntity = materialFirmConverter.materialFirmEditToEntity(MaterialFirmEditReq);
        return Response.ok(materialFirmService.edit(MaterialFirmEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(materialFirmService.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<MaterialFirmOutInfo>> pageQuery(@RequestBody MaterialFirmPageQueryReq materialFirmPageQueryReq) {
        MaterialFirmQueryEntity materialFirmQueryEntity = materialFirmConverter.materialFirmQueryToEntity(materialFirmPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialFirmPageQueryReq.getPageIndex(), materialFirmPageQueryReq.getPageSize());
        PageResult<MaterialFirmEntity> pageResult = materialFirmService.pageQuery(materialFirmQueryEntity, pageQueryEntity);
        PageResult<MaterialFirmOutInfo> MaterialFirmOutInfoPageResult = materialFirmConverter.pageEntityToPageOut(pageResult);
        return Response.ok(MaterialFirmOutInfoPageResult);
    }

    @GetMapping("/listByMaterialCode")
    @ApiOperation(value = "根据料号获取信息")
    @LogAnnotation
    public Response<List<MaterialFirmOutInfo>> listByMaterialCode(@RequestParam(value = "materialCode") String materialCode) {
        return Response.ok(materialFirmService.listByMaterialCode(materialCode));
    }

    @GetMapping("/listAllFirms")
    @ApiOperation(value = "获取所有厂商信息")
    @LogAnnotation
    public Response<List<MaterialFirmOutInfo>> listAllFirms() {
        return Response.ok(materialFirmService.listAllFirms());
    }

}