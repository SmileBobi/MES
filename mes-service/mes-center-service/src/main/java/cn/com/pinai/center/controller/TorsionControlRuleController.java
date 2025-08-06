package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.TorsionControlRuleAddReq;
import cn.com.pinai.center.bean.api.req.TorsionControlRuleEditReq;
import cn.com.pinai.center.bean.api.req.TorsionControlRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TorsionControlRuleOutInfo;
import cn.com.pinai.center.bean.entity.TorsionControlRuleEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleQueryEntity;
import cn.com.pinai.center.converter.TorsionControlRuleConverter;
import cn.com.pinai.center.service.TorsionControlRuleService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping(value = "/center/torsionControlRule")
@Api(tags = "扭力管控规则列表功能")
public class TorsionControlRuleController {

    @Resource
    private TorsionControlRuleConverter torsionControlRuleConverter;
    @Resource
    private TorsionControlRuleService torsionControlRuleService;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody TorsionControlRuleAddReq torsionControlRuleAddReq) {
        TorsionControlRuleEntity torsionControlRuleEntity = torsionControlRuleConverter.torsionControlRuleAddToEntity(torsionControlRuleAddReq);
        return Response.ok(torsionControlRuleService.add(torsionControlRuleEntity));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated TorsionControlRuleEditReq torsionControlRuleEditReq) {
        TorsionControlRuleEntity torsionControlRuleEntity = torsionControlRuleConverter.torsionControlRuleEditToEntity(torsionControlRuleEditReq);
        return Response.ok(torsionControlRuleService.edit(torsionControlRuleEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(torsionControlRuleService.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TorsionControlRuleOutInfo>> pageQuery(@RequestBody TorsionControlRulePageQueryReq torsionControlRulePageQueryReq) {
        TorsionControlRuleQueryEntity TorsionControlRuleQueryEntity = torsionControlRuleConverter.torsionControlRuleQueryToEntity(torsionControlRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(torsionControlRulePageQueryReq.getPageIndex(), torsionControlRulePageQueryReq.getPageSize());
        PageResult<TorsionControlRuleEntity> pageResult = torsionControlRuleService.pageQuery(TorsionControlRuleQueryEntity, pageQueryEntity);
        PageResult<TorsionControlRuleOutInfo> torsionControlRuleOutInfoPageResult = torsionControlRuleConverter.pageEntityToPageOut(pageResult);
        return Response.ok(torsionControlRuleOutInfoPageResult);
    }

    @ApiOperation(value = "扭力标准数据源")
    @PostMapping(value = "listByMaterialCodeAndProduceCode")
    public Response listByMaterialCodeAndProduceCode(@RequestParam(value = "materialCode") String materialCode, @RequestParam(value = "produceCode") String produceCode) {
        return Response.ok(torsionControlRuleService.listByMaterialCodeAndProduceCode(materialCode, produceCode));
    }

    @ApiOperation(value = "单个扭力标准")
    @PostMapping(value = "getOne")
    public Response getOne(@RequestParam(value = "materialCode") String materialCode, @RequestParam(value = "produceCode") String produceCode, @RequestParam(value = "standard") String standard) {
        return Response.ok(torsionControlRuleService.getOne(materialCode, produceCode, standard));
    }
}
