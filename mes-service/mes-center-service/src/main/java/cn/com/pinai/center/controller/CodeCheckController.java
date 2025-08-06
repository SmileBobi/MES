package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.CodeCheckAddReq;
import cn.com.pinai.center.bean.api.req.CodeCheckEditReq;
import cn.com.pinai.center.bean.api.req.CodeCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CodeCheckOutput;
import cn.com.pinai.center.bean.entity.CodeCheckEntity;
import cn.com.pinai.center.bean.entity.CodeCheckQueryEntity;
import cn.com.pinai.center.converter.CodeCheckConverter;
import cn.com.pinai.center.service.CodeCheckService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
* <p>
* 喷码校验表 前端控制器
* </p>
*
* @author pinai
* @since 2025-04-19 08:26:19
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/CodeCheck")
// TODO:定义API
@Api(tags = "料号与喷码校对")
public class CodeCheckController {

    @Resource
    private CodeCheckService codeCheckService;
    @Resource
    private CodeCheckConverter codeCheckConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated CodeCheckAddReq codeCheckAddReq) {
        CodeCheckEntity codeCheckEntity = codeCheckConverter.codeCheckDOAddToEntity
(codeCheckAddReq);
        codeCheckService.add(codeCheckEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CodeCheckEditReq codeCheckEditReq) {
        CodeCheckEntity codeCheckEntity = codeCheckConverter.codeCheckDOEditToEntity(codeCheckEditReq);
        codeCheckService.edit(codeCheckEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CodeCheckOutput>> pageQuery(@RequestBody @Validated CodeCheckPageQueryReq
codeCheckPageQueryReq) {
        CodeCheckQueryEntity codeCheckQueryEntity = codeCheckConverter.codeCheckDOQueryToEntity(codeCheckPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(codeCheckPageQueryReq.getPageIndex(), codeCheckPageQueryReq.getPageSize());
        PageResult<CodeCheckEntity> pageResult = codeCheckService.pageQuery(codeCheckQueryEntity,
pageQueryEntity);
        PageResult<CodeCheckOutput> result = codeCheckConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}