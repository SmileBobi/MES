package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ExaminationScopeAddReq;
import cn.com.pinai.center.bean.api.req.ExaminationScopeEditReq;
import cn.com.pinai.center.bean.api.req.ExaminationScopePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExaminationScopeOutInfo;
import cn.com.pinai.center.bean.entity.ExaminationScopeEntity;
import cn.com.pinai.center.bean.entity.ExaminationScopeQueryEntity;
import cn.com.pinai.center.converter.ExaminationScopeConverter;
import cn.com.pinai.center.service.ExaminationScopeService;
import cn.com.pinai.core.annotation.LogAnnotation;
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
 * @author ljz
 * @date 2024/10/10
 * @description 考察范围控制器
 */
@RestController
@RequestMapping(value = "/center/examinationScope")
@Api(tags = "考察范围列表功能")
public class ExaminationScopeController {

    @Resource
    private ExaminationScopeConverter converter;
    @Resource
    private ExaminationScopeService service;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<Boolean> add(@RequestBody @Validated ExaminationScopeAddReq req) {
        ExaminationScopeEntity entity = converter.addToEntity(req);
        return Response.ok(service.add(entity));
    }

    @ApiOperation(value = "修改")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<Boolean> edit(@RequestBody @Validated ExaminationScopeEditReq req) {
        ExaminationScopeEntity entity = converter.editToEntity(req);
        return Response.ok(service.edit(entity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(service.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ExaminationScopeOutInfo>> pageQuery(@RequestBody ExaminationScopePageQueryReq queryReq) {
        ExaminationScopeQueryEntity ExaminationScopeQueryEntity = converter.queryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<ExaminationScopeEntity> pageResult = service.pageQuery(ExaminationScopeQueryEntity, pageQueryEntity);
        PageResult<ExaminationScopeOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "获取所有的考察范围")
    @PostMapping(value = "listAll")
    @LogAnnotation
    public Response<List<ExaminationScopeEntity>> listAll() {
        return Response.ok(service.listAll());
    }

    @ApiOperation(value = "根据机种获取考察范围")
    @PostMapping(value = "listAllByMachineTypeName")
    @LogAnnotation
    public Response<List<ExaminationScopeEntity>> listAllByMachineTypeName(@RequestParam(value = "machineTypeName") String machineTypeName) {
        return Response.ok(service.listAllByMachineTypeName(machineTypeName));
    }

}
