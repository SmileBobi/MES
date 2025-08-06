package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.GaugeReportRecordFeign;
import cn.com.pinai.center.bean.api.req.GaugeReportRecordPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeReportRecordOutput;
import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeReportRecordQueryEntity;
import cn.com.pinai.center.converter.GaugeReportRecordConverter;
import cn.com.pinai.center.service.GaugeReportRecordService;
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
 * 治具报工记录前端控制器
 *
 *  @author pinai
 * @since 2022-04-26 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeReportRecord")
@Api(tags = "治具报工记录管理")
public class GaugeReportRecordController implements GaugeReportRecordFeign {

    @Resource
    private GaugeReportRecordService gaugeReportRecordService;

    @Resource
    private GaugeReportRecordConverter gaugeReportRecordConverter;

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("id") String id) {
        return Response.ok(gaugeReportRecordService.delete(id));
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeReportRecordOutput>> pageQuery(@RequestBody @Validated GaugeReportRecordPageQueryReq GaugeReportRecordPageQueryReq) {
        GaugeReportRecordQueryEntity GaugeReportRecordQueryEntity = gaugeReportRecordConverter.gaugeReportRecordDOQueryToEntity(GaugeReportRecordPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(GaugeReportRecordPageQueryReq.getPageIndex(), GaugeReportRecordPageQueryReq.getPageSize());
        PageResult<GaugeReportRecordEntity> pageResult = gaugeReportRecordService.pageQuery(GaugeReportRecordQueryEntity, pageQueryEntity);
        PageResult<GaugeReportRecordOutput> result = gaugeReportRecordConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "冶具列表导出")
    public Response<List<GaugeReportRecordOutput>> queryList(GaugeReportRecordPageQueryReq GaugeReportRecordPageQueryReq) {
        GaugeReportRecordQueryEntity GaugeReportRecordQueryEntity = gaugeReportRecordConverter.gaugeReportRecordDOQueryToEntity(GaugeReportRecordPageQueryReq);
        List<GaugeReportRecordEntity> pageResult = gaugeReportRecordService.listQuery(GaugeReportRecordQueryEntity);
        List<GaugeReportRecordOutput> result = gaugeReportRecordConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}