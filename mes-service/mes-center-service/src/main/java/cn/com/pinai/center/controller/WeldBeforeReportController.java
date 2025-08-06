package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.WeldBeforeReportAddReq;
import cn.com.pinai.center.bean.api.req.WeldBeforeReportEditReq;
import cn.com.pinai.center.bean.api.req.WeldBeforeReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.WeldBeforeReportOutput;
import cn.com.pinai.center.bean.entity.WeldBeforeReportEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportQueryEntity;
import cn.com.pinai.center.converter.WeldBeforeReportConverter;
import cn.com.pinai.center.service.WeldBeforeReportService;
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
* 3514线焊接前报工明细表 前端控制器
* </p>
*
* @author pinai
* @since 2024-04-17 14:28:59
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/weldBeforeReport")
// TODO:定义API
@Api(tags = "焊接前报工")
public class WeldBeforeReportController {

    @Resource
    private WeldBeforeReportService weldBeforeReportService;
    @Resource
    private WeldBeforeReportConverter weldBeforeReportConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated WeldBeforeReportAddReq weldBeforeReportAddReq) {
        WeldBeforeReportEntity weldBeforeReportEntity = weldBeforeReportConverter.weldBeforeReportDOAddToEntity
(weldBeforeReportAddReq);
        weldBeforeReportService.add(weldBeforeReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated WeldBeforeReportEditReq weldBeforeReportEditReq) {
        WeldBeforeReportEntity weldBeforeReportEntity = weldBeforeReportConverter.weldBeforeReportDOEditToEntity(weldBeforeReportEditReq);
        weldBeforeReportService.edit(weldBeforeReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<WeldBeforeReportOutput>> pageQuery(@RequestBody @Validated WeldBeforeReportPageQueryReq
weldBeforeReportPageQueryReq) {
        WeldBeforeReportQueryEntity weldBeforeReportQueryEntity = weldBeforeReportConverter.weldBeforeReportDOQueryToEntity(weldBeforeReportPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(weldBeforeReportPageQueryReq.getPageIndex(), weldBeforeReportPageQueryReq.getPageSize());
        PageResult<WeldBeforeReportEntity> pageResult = weldBeforeReportService.pageQuery(weldBeforeReportQueryEntity,
pageQueryEntity);
        PageResult<WeldBeforeReportOutput> result = weldBeforeReportConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}