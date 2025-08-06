package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.AppearanceCheckFeign;
import cn.com.pinai.center.bean.api.req.AppearanceCheckAddReq;
import cn.com.pinai.center.bean.api.req.AppearanceCheckEditReq;
import cn.com.pinai.center.bean.api.req.AppearanceCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.AppearanceCheckOutput;
import cn.com.pinai.center.bean.entity.AppearanceCheckEntity;
import cn.com.pinai.center.bean.entity.AppearanceCheckQueryEntity;
import cn.com.pinai.center.converter.AppearanceCheckConverter;
import cn.com.pinai.center.service.AppearanceCheckService;
import cn.com.pinai.core.annotation.LogAnnotation;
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
import java.util.List;

/**
* <p>
* 外形校验记录表 前端控制器
* </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
@RestController
@RequestMapping("/center/appearanceCheck")
@Api(tags = "外形校验管理")
public class AppearanceCheckController implements AppearanceCheckFeign {

    @Resource
    private AppearanceCheckService appearanceCheckService;
    @Resource
    private AppearanceCheckConverter appearanceCheckConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<List<AppearanceCheckEntity>> add(@RequestBody @Validated AppearanceCheckAddReq appearanceCheckAddReq) {
        AppearanceCheckEntity appearanceCheckEntity = appearanceCheckConverter.appearanceCheckDOAddToEntity (appearanceCheckAddReq);
        return Response.ok(appearanceCheckService.add(appearanceCheckEntity,appearanceCheckAddReq.getDataEntities()));
    }

    @ApiOperation(value = "校验")
    @PostMapping(value = "check")
    public Response check(@RequestBody @Validated AppearanceCheckAddReq appearanceCheckAddReq) {
        AppearanceCheckEntity appearanceCheckEntity = appearanceCheckConverter.appearanceCheckDOAddToEntity
                (appearanceCheckAddReq);
        appearanceCheckService.check(appearanceCheckEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated AppearanceCheckEditReq appearanceCheckEditReq) {
        AppearanceCheckEntity appearanceCheckEntity = appearanceCheckConverter.appearanceCheckDOEditToEntity(appearanceCheckEditReq);
        appearanceCheckService.edit(appearanceCheckEntity);
        return Response.OK_VOID;
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<AppearanceCheckOutput>> pageQuery(@RequestBody @Validated AppearanceCheckPageQueryReq
appearanceCheckPageQueryReq) {
        AppearanceCheckQueryEntity appearanceCheckQueryEntity = appearanceCheckConverter.appearanceCheckDOQueryToEntity(appearanceCheckPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(appearanceCheckPageQueryReq.getPageIndex(), appearanceCheckPageQueryReq.getPageSize());
        PageResult<AppearanceCheckEntity> pageResult = appearanceCheckService.pageQuery(appearanceCheckQueryEntity,
pageQueryEntity);
        PageResult<AppearanceCheckOutput> result = appearanceCheckConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @Override
    public Response<List<AppearanceCheckOutput>> queryList(AppearanceCheckPageQueryReq param) {
        AppearanceCheckQueryEntity appearanceCheckQueryEntity = appearanceCheckConverter.appearanceCheckDOQueryToEntity(param);
        List<AppearanceCheckEntity> pageResult = appearanceCheckService.listQuery(appearanceCheckQueryEntity);
        List<AppearanceCheckOutput> result = appearanceCheckConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}