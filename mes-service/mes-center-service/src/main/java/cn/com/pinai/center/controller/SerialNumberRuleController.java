package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.SerialNumberRuleFeign;
import cn.com.pinai.center.bean.api.req.SerialNumberRuleAddReq;
import cn.com.pinai.center.bean.api.req.SerialNumberRuleEditReq;
import cn.com.pinai.center.bean.api.req.SerialNumberRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberRuleOutput;
import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleQueryEntity;
import cn.com.pinai.center.converter.SerialNumberRuleConverter;
import cn.com.pinai.center.service.SerialNumberRuleService;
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
import java.util.List;

/**
 * <p>
 * 序列号编码规则表 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2023-05-30 09:23:14
 */
@RestController
@RequestMapping("/serialNumberRule")
@Api(tags = "序列号编码规则")
public class SerialNumberRuleController implements SerialNumberRuleFeign {

    @Resource
    private SerialNumberRuleService serialNumberRuleService;
    @Resource
    private SerialNumberRuleConverter serialNumberRuleConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated SerialNumberRuleAddReq serialNumberRuleAddReq) {
        SerialNumberRuleEntity materialBillEntity = serialNumberRuleConverter.serialNumberRuleDOAddToEntity
                (serialNumberRuleAddReq);
        serialNumberRuleService.add(materialBillEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated SerialNumberRuleEditReq serialNumberRuleEditReq) {
        SerialNumberRuleEntity materialBillEntity = serialNumberRuleConverter.serialNumberRuleDOEditToEntity(serialNumberRuleEditReq);
        serialNumberRuleService.edit(materialBillEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam("id") Integer id) {
        serialNumberRuleService.delete(id);
        return Response.OK_VOID;
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<SerialNumberRuleOutput>> pageQuery(@RequestBody @Validated SerialNumberRulePageQueryReq
                                                                          serialNumberRulePageQueryReq) {
        SerialNumberRuleQueryEntity materialBillQueryEntity = serialNumberRuleConverter.serialNumberRuleDOQueryToEntity(serialNumberRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(serialNumberRulePageQueryReq.getPageIndex(), serialNumberRulePageQueryReq.getPageSize());
        PageResult<SerialNumberRuleEntity> pageResult = serialNumberRuleService.pageQuery(materialBillQueryEntity,
                pageQueryEntity);
        PageResult<SerialNumberRuleOutput> result = serialNumberRuleConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<SerialNumberRuleOutput>> queryList(SerialNumberRulePageQueryReq serialNumberRulePageQueryReq) {
        SerialNumberRuleQueryEntity serialNumberRuleQueryEntity = serialNumberRuleConverter.serialNumberRuleDOQueryToEntity(serialNumberRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(serialNumberRulePageQueryReq.getPageIndex(), serialNumberRulePageQueryReq.getPageSize());
        List<SerialNumberRuleEntity> pageResult = serialNumberRuleService.listQuery(serialNumberRuleQueryEntity, pageQueryEntity);
        List<SerialNumberRuleOutput> result = serialNumberRuleConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询单个物料编码规则")
    @PostMapping(value = "getByMaterialCode")
    public Response<SerialNumberRuleEntity> getByMaterialCode(@RequestParam(value = "materialCode") @NotBlank(message = "物料编码不能为空") String materialCode) {
        return Response.ok(serialNumberRuleService.getByMaterialCode(materialCode));
    }
}