package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.MaterialBillAddReq;
import cn.com.pinai.center.bean.api.req.MaterialBillEditReq;
import cn.com.pinai.center.bean.api.req.MaterialBillPageQueryReq;
import cn.com.pinai.center.bean.api.req.MaterialHandleReq;
import cn.com.pinai.center.bean.api.resp.MaterialBillOutput;
import cn.com.pinai.center.bean.api.resp.MaterialBillQueryOutput;
import cn.com.pinai.center.bean.entity.MaterialBillEntity;
import cn.com.pinai.center.bean.entity.MaterialBillQueryEntity;
import cn.com.pinai.center.converter.MaterialBillConverter;
import cn.com.pinai.center.service.MaterialBillService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportMaterialBill;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.feign.ExcelImportMaterialBillFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Locale;

/**
 * <p>
 * 物料清单表 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2023-05-30 09:23:14
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/materialBill")
// TODO:定义API
@Api(tags = "物料清单")
public class MaterialBillController implements ExcelImportMaterialBillFeign {

    @Resource
    private MaterialBillService materialBillService;
    @Resource
    private MaterialBillConverter materialBillConverter;

    @Override
    public Response importSingleData(ExcelImportMaterialBill data) {
        MaterialBillEntity entity = materialBillConverter.importDataToEntity(data);
        entity.setCreateUser(data.getUserId());
        entity.setUpdateUser(data.getUserId());
        materialBillService.add(entity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated MaterialBillAddReq materialBillAddReq) {
        MaterialBillEntity materialBillEntity = materialBillConverter.materialBillDOAddToEntity
                (materialBillAddReq);
        materialBillEntity.setCompany(materialBillAddReq.getCompany().toUpperCase(Locale.ROOT));
        materialBillService.add(materialBillEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated MaterialBillEditReq materialBillEditReq) {
        MaterialBillEntity materialBillEntity = materialBillConverter.materialBillDOEditToEntity(materialBillEditReq);
        materialBillService.edit(materialBillEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<MaterialBillOutput>> pageQuery(@RequestBody @Validated MaterialBillPageQueryReq
                                                                      materialBillPageQueryReq) {
        MaterialBillQueryEntity materialBillQueryEntity = materialBillConverter.materialBillDOQueryToEntity(materialBillPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialBillPageQueryReq.getPageIndex(), materialBillPageQueryReq.getPageSize());
        PageResult<MaterialBillEntity> pageResult = materialBillService.pageQuery(materialBillQueryEntity,
                pageQueryEntity);
        PageResult<MaterialBillOutput> result = materialBillConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "物料清单处理（审核,反审核,删除）")
    @PostMapping(value = "handle")
    @LogAnnotation
    public Response<HandleResultOutInfo> handle(@RequestBody @Validated MaterialHandleReq materialHandleReq) {
        return Response.ok(materialBillService.handleMaterial(materialHandleReq));
    }

    @ApiOperation(value = "根据物料编码获取TCO料号")
    @GetMapping(value = "getByMaterialCode")
    public Response<List<MaterialBillQueryOutput>> getByMaterialCode(@RequestParam("materialCode") String materialCode) {
        return Response.ok(materialBillService.getByMaterialCode(materialCode));
    }

    @ApiOperation(value = "根据物料编码料号获取物料清单信息")
    @PostMapping(value = "/getByMaterialCodeAndRawMaterialCode")
    public Response<MaterialBillEntity> getByMaterialCodeAndRawMaterialCode(@RequestBody MaterialBillEntity materialBillEntity) {
        return Response.ok(materialBillService.getByEntity(materialBillEntity));
    }
}