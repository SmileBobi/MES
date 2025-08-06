package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlOutput;
import cn.com.pinai.center.bean.entity.PressFitReportEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlQueryEntity;
import cn.com.pinai.center.converter.ProcessConditionControlConverter;
import cn.com.pinai.center.service.ProcessConditionControlService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 制程条件管制 前端控制器
* </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
@RestController
@RequestMapping("/center/processConditionControl")
@Api(tags = "制程条件管制管理")
public class ProcessConditionControlController {

    @Resource
    private ProcessConditionControlService processConditionControlService;
    @Resource
    private ProcessConditionControlConverter processConditionControlConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ProcessConditionControlAddReq processConditionControlAddReq) {
        ProcessConditionControlEntity processConditionControlEntity = processConditionControlConverter.processConditionControlDOAddToEntity
(processConditionControlAddReq);
        processConditionControlService.add(processConditionControlEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ProcessConditionControlEditReq processConditionControlEditReq) {
        ProcessConditionControlEntity processConditionControlEntity = processConditionControlConverter.processConditionControlDOEditToEntity(processConditionControlEditReq);
        processConditionControlService.edit(processConditionControlEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProcessConditionControlOutput>> pageQuery(@RequestBody @Validated ProcessConditionControlPageQueryReq
processConditionControlPageQueryReq) {
        ProcessConditionControlQueryEntity processConditionControlQueryEntity = processConditionControlConverter.processConditionControlDOQueryToEntity(processConditionControlPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(processConditionControlPageQueryReq.getPageIndex(), processConditionControlPageQueryReq.getPageSize());
        PageResult<ProcessConditionControlEntity> pageResult = processConditionControlService.pageQuery(processConditionControlQueryEntity,
pageQueryEntity);
        PageResult<ProcessConditionControlOutput> result = processConditionControlConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") Long id) {
        return Response.ok(processConditionControlService.deleteById(id));
    }

    @ApiOperation(value = "查询测试数据")
    @PostMapping(value = "queryAllCheckData")
    public Response<List<ProcessConditionControlOutput>> queryAllCheckData(@RequestBody @Validated ProcessConditionControlQueryReq queryReq) {
        return Response.ok(processConditionControlConverter.entitiesToOutList(processConditionControlService.queryAllCheckData(queryReq.getMaterialCode(),queryReq.getWorkProcedureCode())));
    }
}