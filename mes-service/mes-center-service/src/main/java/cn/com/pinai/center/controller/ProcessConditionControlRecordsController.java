package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.ProcessConditionControlFeign;
import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsAddReq;
import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsEditReq;
import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlRecordsOutInfo;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsQueryEntity;
import cn.com.pinai.center.converter.ProcessConditionControlRecordsConverter;
import cn.com.pinai.center.service.ProcessConditionControlRecordsService;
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
* 制程条件管制 前端控制器
* </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
@RestController
@RequestMapping("/center/processConditionControlRecords")
@Api(tags = "制程条件管制纪录管理")
public class ProcessConditionControlRecordsController implements ProcessConditionControlFeign {

    @Resource
    private ProcessConditionControlRecordsService processConditionControlRecordsService;
    @Resource
    private ProcessConditionControlRecordsConverter processConditionControlRecordsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ProcessConditionControlRecordsAddReq processConditionControlRecordsAddReq) {
        ProcessConditionControlRecordsEntity processConditionControlRecordsEntity = processConditionControlRecordsConverter.processConditionControlRecordsDOAddToEntity
(processConditionControlRecordsAddReq);
        processConditionControlRecordsService.add(processConditionControlRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ProcessConditionControlRecordsEditReq processConditionControlRecordsEditReq) {
        ProcessConditionControlRecordsEntity processConditionControlRecordsEntity = processConditionControlRecordsConverter.processConditionControlRecordsDOEditToEntity(processConditionControlRecordsEditReq);
        processConditionControlRecordsService.edit(processConditionControlRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<ProcessConditionControlRecordsOutInfo>> pageQuery(@RequestBody @Validated ProcessConditionControlRecordsPageQueryReq
processConditionControlRecordsPageQueryReq) {
        ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity = processConditionControlRecordsConverter.processConditionControlRecordsDOQueryToEntity(processConditionControlRecordsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(processConditionControlRecordsPageQueryReq.getPageIndex(), processConditionControlRecordsPageQueryReq.getPageSize());
        PageResult<ProcessConditionControlRecordsEntity> pageResult = processConditionControlRecordsService.pageQuery(processConditionControlRecordsQueryEntity,
pageQueryEntity);
        PageResult<ProcessConditionControlRecordsOutInfo> result = processConditionControlRecordsConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }


    @Override
    public Response<List<ProcessConditionControlRecordsOutInfo>> queryList(ProcessConditionControlRecordsPageQueryReq param) {
        ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity = processConditionControlRecordsConverter.queryReqToEntity(param);
        List<ProcessConditionControlRecordsEntity> pageResult = processConditionControlRecordsService.queryList(processConditionControlRecordsQueryEntity);
        List<ProcessConditionControlRecordsOutInfo> result = processConditionControlRecordsConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}