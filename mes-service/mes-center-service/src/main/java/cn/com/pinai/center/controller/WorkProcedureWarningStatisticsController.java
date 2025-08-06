package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.WarningStatisticsFeign;
import cn.com.pinai.center.bean.api.req.WeldReworkPageQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsPageQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsQueryReq;
import cn.com.pinai.center.bean.api.resp.WeldReworkOutput;
import cn.com.pinai.center.bean.api.resp.WorkProcedureWarningStatisticsOutput;
import cn.com.pinai.center.bean.entity.WeldReworkEntity;
import cn.com.pinai.center.bean.entity.WeldReworkQueryEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsQueryEntity;
import cn.com.pinai.center.converter.WorkProcedureWarningStatisticsConverter;
import cn.com.pinai.center.service.WorkProcedureWarningStatisticsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningStatisticsHomePageOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningStatisticsOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author junhe
 * @date 2024/05/23 14:53
 */
@RestController
@RequestMapping("/center/workProcedureWarningStatistics")
@Api(tags = "工序良率预警统计")
@Slf4j
public class WorkProcedureWarningStatisticsController implements WarningStatisticsFeign {

    @Resource
    private WorkProcedureWarningStatisticsService workProcedureWarningStatisticsService;

    @Resource
    private WorkProcedureWarningStatisticsConverter workProcedureWarningStatisticsConverter;


    @Override
    @ApiOperation(value = "工序良率预警统计列表查询")
    @PostMapping("pageQuery")
    @ResponseBody
    public Response<PageResult<WorkProcedureWarningStatisticsOutput>> pageQuery(@RequestBody @Validated WorkProcedureWarningStatisticsPageQueryReq workProcedureWarningStatisticsPageQueryReq){
        WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity = workProcedureWarningStatisticsConverter.reqToWorkProcedureWarningStatisticsQueryEntity(workProcedureWarningStatisticsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(workProcedureWarningStatisticsPageQueryReq.getPageIndex(), workProcedureWarningStatisticsPageQueryReq.getPageSize());
        PageResult<WorkProcedureWarningStatisticsEntity> pageResult = workProcedureWarningStatisticsService.workProcedureWarningStatisticsQuery(workProcedureWarningStatisticsQueryEntity, pageQueryEntity);
        PageResult<WorkProcedureWarningStatisticsOutput> result = workProcedureWarningStatisticsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "工序良率预警首页显示")
    @PostMapping("queryStatistics")
    @ResponseBody
    public Response<List<WorkProcedureWarningStatisticsHomePageOutInfo>> queryStatistics(){
        return Response.ok(workProcedureWarningStatisticsService.queryStatistics());
    }

    @ApiOperation(value = "工序良率趋势图显示")
    @PostMapping("queryStatisticsPicture")
    @ResponseBody
    public Response<List<WorkProcedureWarningStatisticsHomePageOutInfo>> queryStatisticsPicture(@RequestParam("dayFlag") String dayFlag){
        return Response.ok(workProcedureWarningStatisticsService.queryStatisticsPicture(dayFlag));
    }

    @Override
    public Response<List<WorkProcedureWarningStatisticsOutput>> queryList(WorkProcedureWarningStatisticsPageQueryReq workProcedureWarningStatisticsPageQueryReq) {
        WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity = workProcedureWarningStatisticsConverter.reqToWorkProcedureWarningStatisticsQueryEntity(workProcedureWarningStatisticsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(workProcedureWarningStatisticsPageQueryReq.getPageIndex(), workProcedureWarningStatisticsPageQueryReq.getPageSize());
        List<WorkProcedureWarningStatisticsEntity> pageResult = workProcedureWarningStatisticsService.queryList(workProcedureWarningStatisticsQueryEntity, pageQueryEntity);
        List<WorkProcedureWarningStatisticsOutput> result = workProcedureWarningStatisticsConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}
