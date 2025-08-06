package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.PullControlRuleAddReq;
import cn.com.pinai.center.bean.api.req.PullControlRuleEditReq;
import cn.com.pinai.center.bean.api.req.PullControlRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PullControlRuleOutInfo;
import cn.com.pinai.center.bean.entity.PullControlRuleEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleQueryEntity;
import cn.com.pinai.center.converter.PullControlRuleConverter;
import cn.com.pinai.center.service.PullControlRuleService;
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
@RequestMapping(value = "/center/pullControlRule")
@Api(tags = "拉力管控规则列表功能")
public class PullControlRuleController {

    @Resource
    private PullControlRuleConverter pullControlRuleConverter;
    @Resource
    private PullControlRuleService pullControlRuleService;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody PullControlRuleAddReq pullControlRuleAddReq) {
        PullControlRuleEntity pullControlRuleEntity = pullControlRuleConverter.pullControlRuleAddToEntity(pullControlRuleAddReq);
        return Response.ok(pullControlRuleService.add(pullControlRuleEntity));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated PullControlRuleEditReq pullControlRuleEditReq) {
        PullControlRuleEntity pullControlRuleEntity = pullControlRuleConverter.pullControlRuleEditToEntity(pullControlRuleEditReq);
        return Response.ok(pullControlRuleService.edit(pullControlRuleEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(pullControlRuleService.delete(id));
    }


    @ApiOperation(value = "拉力标准数据源")
    @PostMapping(value = "listByMaterialCodeAndProduceCode")
    public Response listByMaterialCodeAndProduceCode(@RequestParam(value = "materialCode") String materialCode, @RequestParam(value = "produceCode") String produceCode) {
        return Response.ok(pullControlRuleService.listByMaterialCodeAndProduceCode(materialCode, produceCode));
    }

    @ApiOperation(value = "单个拉力标准")
    @PostMapping(value = "getOne")
    public Response getOne(@RequestParam(value = "materialCode") String materialCode, @RequestParam(value = "produceCode") String produceCode, @RequestParam(value = "standardName") String standardName) {
        return Response.ok(pullControlRuleService.getOne(materialCode, produceCode, standardName));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<PullControlRuleOutInfo>> pageQuery(@RequestBody PullControlRulePageQueryReq pullControlRulePageQueryReq) {
        PullControlRuleQueryEntity pullControlRuleQueryEntity = pullControlRuleConverter.pullControlRuleQueryToEntity(pullControlRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(pullControlRulePageQueryReq.getPageIndex(), pullControlRulePageQueryReq.getPageSize());
        PageResult<PullControlRuleEntity> pageResult = pullControlRuleService.pageQuery(pullControlRuleQueryEntity, pageQueryEntity);
        PageResult<PullControlRuleOutInfo> pullControlRuleOutInfoPageResult = pullControlRuleConverter.pageEntityToPageOut(pageResult);
        return Response.ok(pullControlRuleOutInfoPageResult);
    }

}
