package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.MaterialModelComparisonAddReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonEditReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonHandleReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonQueryReq;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonEntity;
import cn.com.pinai.center.converter.MaterialModelComparisonConverter;
import cn.com.pinai.center.service.MaterialModelComparisonService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.center.bean.api.resp.MaterialModelComparisonOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 物料TCO型号对照管理
 *
 * 2024.11.1与"TCO料号型号关联"功能合并
 * @author LJZ
 * @date 2023/05/29 16:23
 */
@RestController
@RequestMapping("/center/materialModelComparison")
@Api(tags = "物料TCO型号对照管理")
@Slf4j
public class MaterialModelComparisonController {

    @Resource
    private MaterialModelComparisonService materialModelComparisonService;

    @Resource
    private MaterialModelComparisonConverter materialModelComparisonConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response add(@Validated @RequestBody MaterialModelComparisonAddReq req) {
        MaterialModelComparisonEntity entity = materialModelComparisonConverter.addToEntity(req);
        materialModelComparisonService.add(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response edit(@Validated @RequestBody MaterialModelComparisonEditReq req) {
        MaterialModelComparisonEntity entity = materialModelComparisonConverter.editToEntity(req);
        materialModelComparisonService.edit(entity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "列表查询")
    @PostMapping("pageQuery")
    @ResponseBody
    public Response<PageResult<MaterialModelComparisonOutInfo>> pageQuery(@RequestBody @Validated MaterialModelComparisonQueryReq materialQueryReq){
        return Response.ok(materialModelComparisonService.materialModelComparisonQuery(materialQueryReq));
    }

    @ApiOperation(value = "单个删除")
    @GetMapping(value = "delete/{code}")
    @LogAnnotation
    public Response<Boolean> delete(@PathVariable("code") String code) {
        return Response.ok(materialModelComparisonService.delete(code));
    }

    @ApiOperation(value = "根据物料编码获取详情信息")
    @GetMapping(value = "detail")
    public Response<MaterialModelComparisonOutInfo> detail(@RequestParam("code") String code) {
        MaterialModelComparisonEntity materialEntity = materialModelComparisonService.detail(code);
        return Response.ok(materialModelComparisonConverter.entityToOut(materialEntity));
    }

    @ApiOperation(value = "物料物料TCO型号处理（审核,反审核）")
    @PostMapping(value = "handle")
    @LogAnnotation
    public Response<HandleResultOutInfo> handle(@RequestBody @Validated MaterialModelComparisonHandleReq materialHandleReq) {
        return Response.ok(materialModelComparisonService.handleMaterial(materialHandleReq));
    }

    @ApiOperation(value = "查询所有已审核的物料TCO型号")
    @GetMapping(value = "queryAll")
    public Response<List<MaterialModelComparisonOutInfo>> queryAll() {
        return Response.ok(materialModelComparisonService.MaterialModelComparisonQueryAll());
    }

}
