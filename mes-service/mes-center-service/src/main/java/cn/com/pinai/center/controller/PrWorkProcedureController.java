package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.core.annotation.LogAnnotation;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import cn.com.pinai.center.bean.api.req.PrWorkProcedureAddReq;
import cn.com.pinai.center.bean.api.req.PrWorkProcedureEditReq;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.bean.api.req.PrWorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.center.converter.PrWorkProcedureConverter;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:59
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/prWorkProcedure")
// TODO:定义API
@Api(tags = "工艺路线工序管理")
public class PrWorkProcedureController {

    @Resource
    private PrWorkProcedureService prWorkProcedureService;

    @Resource
    private PrWorkProcedureConverter prWorkProcedureConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated PrWorkProcedureAddReq tPrWorkProcedureAddReq) {
        PrWorkProcedureEntity prWorkProcedureEntity = prWorkProcedureConverter.prWorkProcedureDOAddToEntity
                (tPrWorkProcedureAddReq);
        prWorkProcedureService.add(prWorkProcedureEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated PrWorkProcedureEditReq tPrWorkProcedureEditReq) {
        PrWorkProcedureEntity prWorkProcedureEntity = prWorkProcedureConverter.prWorkProcedureDOEditToEntity(tPrWorkProcedureEditReq);
        prWorkProcedureService.edit(prWorkProcedureEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "工艺路线工序查询")
    @PostMapping(value = "queryAll")
    public Response<List<PrWorkProcedureOutput>> queryAll(@RequestBody @Validated PrWorkProcedureQueryReq
                                                                  prWorkProcedureQueryReq) {
        PrWorkProcedureQueryEntity prWorkProcedureQueryEntity = prWorkProcedureConverter.prWorkProcedureDOQueryToEntity(prWorkProcedureQueryReq);
        return Response.ok(prWorkProcedureService.queryAllByProcessCode(prWorkProcedureQueryEntity));
    }

    @ApiOperation(value = "获取工艺路线所有工序")
    @PostMapping(value = "queryAllWorkProcedure")
    public Response<List<PrWorkProcedureOutput>> queryAllWorkProcedure(@RequestParam("materialCode") String materialCode) {
        return Response.ok(prWorkProcedureService.queryAllWorkProcedure(materialCode));
    }

    @ApiOperation(value = "获取工艺路线所有报工工序")
    @PostMapping(value = "queryAllReportWorkProcedure")
    public Response<List<WorkProcedureOutInfo>> queryAllReportWorkProcedure(@RequestParam("materialCode") String materialCode) {
        return prWorkProcedureService.queryAllReportWorkProcedure(materialCode);
    }
}