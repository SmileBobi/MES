package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.MaterialGaugeAddReq;
import cn.com.pinai.center.bean.api.req.MaterialGaugeEditReq;
import cn.com.pinai.center.bean.api.req.MaterialGaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialGaugeOutput;
import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.MaterialGaugeEntity;
import cn.com.pinai.center.bean.entity.MaterialGaugeQueryEntity;
import cn.com.pinai.center.converter.MaterialGaugeConverter;
import cn.com.pinai.center.service.MaterialGaugeService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.EquipmentOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 料号与磨具关系表 前端控制器
* </p>
*
* @author pinai
* @since 2024-06-21 10:07:38
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/materialGauge")
// TODO:定义API
@Api(tags = "料号与磨具关系管理")
public class MaterialGaugeController {

    @Resource
    private MaterialGaugeService materialGaugeService;
    @Resource
    private MaterialGaugeConverter materialGaugeConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated MaterialGaugeAddReq materialGaugeAddReq) {
        MaterialGaugeEntity materialGaugeEntity = materialGaugeConverter.materialGaugeDOAddToEntity
(materialGaugeAddReq);
        materialGaugeService.add(materialGaugeEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated MaterialGaugeEditReq materialGaugeEditReq) {
        MaterialGaugeEntity materialGaugeEntity = materialGaugeConverter.materialGaugeDOEditToEntity(materialGaugeEditReq);
        materialGaugeService.edit(materialGaugeEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<MaterialGaugeOutput>> pageQuery(@RequestBody @Validated MaterialGaugePageQueryReq
materialGaugePageQueryReq) {
        MaterialGaugeQueryEntity materialGaugeQueryEntity = materialGaugeConverter.materialGaugeDOQueryToEntity(materialGaugePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialGaugePageQueryReq.getPageIndex(), materialGaugePageQueryReq.getPageSize());
        PageResult<MaterialGaugeEntity> pageResult = materialGaugeService.pageQuery(materialGaugeQueryEntity,
pageQueryEntity);
        PageResult<MaterialGaugeOutput> result = materialGaugeConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") Long id) {
        return Response.ok(materialGaugeService.deleteById(id));
    }


    @PostMapping(value = "getListByMaterialCode")
    @ApiOperation(value = "根据物料编码查询治具编号")
    public Response<List<MaterialGaugeOutput>> getListByMaterialCode(@RequestParam(value = "materialCode") String materialCode,@RequestParam("gaugeCode") String gaugeCode) {
        List<MaterialGaugeEntity> materialGaugeEntities = materialGaugeService.getListByMaterialCode(materialCode,gaugeCode);
        return Response.ok(materialGaugeConverter.entitiesToOutList(materialGaugeEntities));
    }
}