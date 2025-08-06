package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.VerifyRuleAddReq;
import cn.com.pinai.center.bean.api.req.VerifyRuleEditReq;
import cn.com.pinai.center.bean.api.req.VerifyRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.VerifyRuleOutput;
import cn.com.pinai.center.bean.entity.VerifyRuleEntity;
import cn.com.pinai.center.bean.entity.VerifyRuleQueryEntity;
import cn.com.pinai.center.converter.VerifyRuleConverter;
import cn.com.pinai.center.service.VerifyRuleService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 序列号编码规则表 前端控制器
* </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/verifyRule")
// TODO:定义API
@Api(tags = "编码规则管理")
public class VerifyRuleController {

    @Resource
    private VerifyRuleService verifyRuleService;
    @Resource
    private VerifyRuleConverter verifyRuleConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated VerifyRuleAddReq verifyRuleAddReq) {
        VerifyRuleEntity verifyRuleEntity = verifyRuleConverter.verifyRuleDOAddToEntity
(verifyRuleAddReq);
        verifyRuleService.add(verifyRuleEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated VerifyRuleEditReq verifyRuleEditReq) {
        VerifyRuleEntity verifyRuleEntity = verifyRuleConverter.verifyRuleDOEditToEntity(verifyRuleEditReq);
        verifyRuleService.edit(verifyRuleEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") Long id) {
        return Response.ok(verifyRuleService.delete(id));
    }

    @ApiOperation(value = "查询所有编码规则")
    @GetMapping(value = "list")
    public Response<List<VerifyRuleOutput>> list() {
        List<VerifyRuleEntity> gaugeEntities = verifyRuleService.getAllList();
        return Response.ok(verifyRuleConverter.entitiesToOutList(gaugeEntities));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<VerifyRuleOutput>> pageQuery(@RequestBody @Validated VerifyRulePageQueryReq
verifyRulePageQueryReq) {
        VerifyRuleQueryEntity verifyRuleQueryEntity = verifyRuleConverter.verifyRuleDOQueryToEntity(verifyRulePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(verifyRulePageQueryReq.getPageIndex(), verifyRulePageQueryReq.getPageSize());
        PageResult<VerifyRuleEntity> pageResult = verifyRuleService.pageQuery(verifyRuleQueryEntity,
pageQueryEntity);
        PageResult<VerifyRuleOutput> result = verifyRuleConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}