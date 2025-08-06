package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.FirstSampleReportFeign;
import cn.com.pinai.center.bean.api.req.FirstSampleReportAddReq;
import cn.com.pinai.center.bean.api.req.FirstSampleReportEditReq;
import cn.com.pinai.center.bean.api.req.FirstSampleReportQueryReq;
import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutInfo;
import cn.com.pinai.center.bean.entity.FirstSampleReportEntity;
import cn.com.pinai.center.bean.entity.FirstSampleReportQueryEntity;
import cn.com.pinai.center.converter.FirstSampleReportConverter;
import cn.com.pinai.center.service.FirstSampleReportService;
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
* 首样报告 前端控制器
* </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
@RestController
@RequestMapping("/center/firstSampleReport")
@Api(tags = "首样报告管理")
public class FirstSampleReportController implements FirstSampleReportFeign {

    @Resource
    private FirstSampleReportService firstSampleReportService;
    @Resource
    private FirstSampleReportConverter firstSampleReportConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated FirstSampleReportAddReq firstSampleReportAddReq) {
        FirstSampleReportEntity firstSampleReportEntity = firstSampleReportConverter.firstSampleReportDOAddToEntity
(firstSampleReportAddReq);
        firstSampleReportService.add(firstSampleReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated FirstSampleReportEditReq firstSampleReportEditReq) {
        FirstSampleReportEntity firstSampleReportEntity = firstSampleReportConverter.firstSampleReportDOEditToEntity(firstSampleReportEditReq);
        firstSampleReportService.edit(firstSampleReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<FirstSampleReportOutInfo>> pageQuery(FirstSampleReportQueryReq param) {
        FirstSampleReportQueryEntity firstSampleReportQueryEntity = firstSampleReportConverter.firstSampleReportDOQueryToEntity(param);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(param.getPageIndex(), param.getPageSize());
        PageResult<FirstSampleReportEntity> pageResult = firstSampleReportService.pageQuery(firstSampleReportQueryEntity,
                pageQueryEntity);
        PageResult<FirstSampleReportOutInfo> result = firstSampleReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    public Response<List<FirstSampleReportOutInfo>> queryList(FirstSampleReportQueryReq param) {
        FirstSampleReportQueryEntity firstSampleReportQueryEntity = firstSampleReportConverter.firstSampleReportDOQueryToEntity(param);
        List<FirstSampleReportEntity> pageResult = firstSampleReportService.queryList(firstSampleReportQueryEntity);
        List<FirstSampleReportOutInfo> result = firstSampleReportConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}