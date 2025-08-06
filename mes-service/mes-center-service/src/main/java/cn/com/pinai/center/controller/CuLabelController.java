package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.CuLabelAddReq;
import cn.com.pinai.center.bean.api.req.CuLabelEditReq;
import cn.com.pinai.center.bean.api.req.CuLabelPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CuLabelOutput;
import cn.com.pinai.center.bean.entity.CuLabelEntity;
import cn.com.pinai.center.bean.entity.CuLabelQueryEntity;
import cn.com.pinai.center.converter.CuLabelConverter;
import cn.com.pinai.center.service.CuLabelService;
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
* cu标签 前端控制器
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/cuLabel")
// TODO:定义API
@Api(tags = "cu标签管理")
public class CuLabelController {

    @Resource
    private CuLabelService cuLabelService;
    @Resource
    private CuLabelConverter cuLabelConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated CuLabelAddReq cuLabelAddReq) {
        CuLabelEntity cuLabelEntity = cuLabelConverter.cuLabelDOAddToEntity
(cuLabelAddReq);
        cuLabelService.add(cuLabelEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CuLabelEditReq cuLabelEditReq) {
        CuLabelEntity cuLabelEntity = cuLabelConverter.cuLabelDOEditToEntity(cuLabelEditReq);
        cuLabelService.edit(cuLabelEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CuLabelOutput>> pageQuery(@RequestBody @Validated CuLabelPageQueryReq
cuLabelPageQueryReq) {
        CuLabelQueryEntity cuLabelQueryEntity = cuLabelConverter.cuLabelDOQueryToEntity(cuLabelPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(cuLabelPageQueryReq.getPageIndex(), cuLabelPageQueryReq.getPageSize());
        PageResult<CuLabelEntity> pageResult = cuLabelService.pageQuery(cuLabelQueryEntity,
pageQueryEntity);
        PageResult<CuLabelOutput> result = cuLabelConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}