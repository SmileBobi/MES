package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.SerialNumberMarkingConfigAddReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingConfigEditReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingConfigPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberMarkingConfigOutput;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigQueryEntity;
import cn.com.pinai.center.converter.SerialNumberMarkingConfigConverter;
import cn.com.pinai.center.service.SerialNumberMarkingConfigService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * <p>
 * 喷码配置表 前端控制器
 * </p>
 *
 * @author ljzong
 */
@RestController
@RequestMapping("/center/SerialNumberMarkingConfig")
@Api(tags = "喷码配置管理")
public class SerialNumberMarkingConfigController {

    @Resource
    private SerialNumberMarkingConfigService service;
    @Resource
    private SerialNumberMarkingConfigConverter converter;

    @ApiOperation(value = "添加")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<Boolean> add(@RequestBody @Validated SerialNumberMarkingConfigAddReq req) {
        return Response.ok(service.add(converter.serialNumberMarkingConfigAddReqToEntity(req)));
    }

    @ApiOperation(value = "修改")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<Boolean> edit(@RequestBody @Validated SerialNumberMarkingConfigEditReq req) {
        return Response.ok(service.edit(converter.serialNumberMarkingConfigEditReqToEntity(req)));
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response<Boolean> delete(@RequestParam(value = "id") Long id) {
        return Response.ok(service.delete(id));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<SerialNumberMarkingConfigOutput>> pageQuery(@RequestBody @Validated SerialNumberMarkingConfigPageQueryReq queryReq) {
        SerialNumberMarkingConfigQueryEntity materialBillQueryEntity = converter.serialNumberMarkingConfigDOQueryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<SerialNumberMarkingConfigEntity> pageResult = service.pageQuery(materialBillQueryEntity,
                pageQueryEntity);
        PageResult<SerialNumberMarkingConfigOutput> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}