package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.GaugeFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.api.resp.GaugeUseOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.converter.GaugeMaintenanceRecordConverter;
import cn.com.pinai.center.service.GaugeService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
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
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@RestController
@RequestMapping("/center/gauge")
@Api(tags = "治具管理")
public class GaugeController implements GaugeFeign {

    @Resource
    private GaugeService gaugeService;

    @Resource
    private GaugeConverter gaugeConverter;

    @Resource
    private BatchHelper batchHelper;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Resource
    private GaugeMaintenanceRecordConverter gaugeMaintenanceRecordConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated GaugeAddReq gaugeAddReq) {
        GaugeEntity gaugeEntity = gaugeConverter.gaugeDOAddToEntity(gaugeAddReq);
        gaugeService.add(gaugeEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated GaugeEditReq gaugeEditReq) {
        GaugeEntity gaugeEntity = gaugeConverter.gaugeDOEditToEntity(gaugeEditReq);
        gaugeService.edit(gaugeEntity);
        return Response.OK_VOID;
    }


    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("gaugeCode") String gaugeCode) {
        return Response.ok(gaugeService.delete(gaugeCode));
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<GaugeOutput>> pageQuery(@RequestBody @Validated GaugePageQueryReq gaugePageQueryReq) {
        GaugeQueryEntity gaugeQueryEntity = gaugeConverter.gaugeDOQueryToEntity(gaugePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugePageQueryReq.getPageIndex(), gaugePageQueryReq.getPageSize());
        PageResult<GaugeEntity> pageResult = gaugeService.pageQuery(gaugeQueryEntity, pageQueryEntity);
        PageResult<GaugeOutput> result = gaugeConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "冶具列表导出")
    public Response<List<GaugeOutput>> queryList(GaugePageQueryReq gaugePageQueryReq) {
        GaugeQueryEntity gaugeQueryEntity = gaugeConverter.gaugeDOQueryToEntity(gaugePageQueryReq);
        List<GaugeEntity> pageResult = gaugeService.listQuery(gaugeQueryEntity);
        List<GaugeOutput> result = gaugeConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    @ApiOperation(value = "批量审核处理")
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = gaugeConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.GAUGE.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

    @PostMapping(value = "addGaugeUpkeep")
    @LogAnnotation
    @ApiOperation(value = "新增产品保养记录")
    public Response addGaugeUpkeep(@RequestParam("gaugeCode") String gaugeCode) {
        gaugeService.addGaugeUpkeep(gaugeCode);
        return Response.OK_VOID;
    }

    @PostMapping(value = "endGaugeUpkeep")
    @LogAnnotation
    @ApiOperation(value = "结束治具保养记录")
    public Response endGaugeUpkeep(@RequestParam("gaugeCode") String gaugeCode) {
        gaugeService.endGaugeUpkeep(gaugeCode);
        return Response.OK_VOID;
    }

    @PostMapping(value = "endGaugeUpkeepNew")
    @LogAnnotation
    @ApiOperation(value = "结束治具保养记录(新)")
    public Response endGaugeUpkeepNew(@RequestBody @Validated EndGaugeUpkeepNewReq endGaugeUpkeepNewReq) {
        List<Integer> upkeepItems = endGaugeUpkeepNewReq.getUpkeepItems();
        String gaugeCode = endGaugeUpkeepNewReq.getGaugeCode();
        gaugeService.endGaugeUpkeepNew(gaugeCode, upkeepItems);
        return Response.OK_VOID;
    }

    @PostMapping(value = "getGaugeBindNum")
    @ApiOperation(value = "治具绑定序列号个数")
    public Response<Integer> getGaugeBindNum(@RequestParam("gaugeCode") String gaugeCode) {
        GaugeCacheEntity entity = reportMsgCacheService.getGaugeCache(gaugeCode);
        if (entity == null) {
            return Response.ok(0);
        }
        return Response.ok(entity.getProductionCodes().size());
    }

    @ApiOperation(value = "查找所有已审核的冶具")
    @GetMapping(value = "listAvailableGauge")
    public Response<List<GaugeOutput>> listAvailableGauge() {
        List<GaugeEntity> gaugeEntities = gaugeService.listAvailableGauge();
        return Response.ok(gaugeConverter.entitiesToOutList(gaugeEntities));
    }

    @ApiOperation(value = "查找所有非报工的冶具")
    @GetMapping(value = "listNoReportGauge")
    public Response<List<GaugeOutput>> listNoReportGauge(@RequestParam("category") String category) {
        List<GaugeEntity> gaugeEntities = gaugeService.listNoReportGauge(category);
        return Response.ok(gaugeConverter.entitiesToOutList(gaugeEntities));
    }

    @PostMapping(value = "getGaugeUsed")
    @ApiOperation(value = "获取治具使用情况")
    public Response<GaugeUseOutput> getGaugeUsed(@RequestParam("gaugeCode") String gaugeCode) {
        return gaugeService.gaugeUseCheck(gaugeCode);
    }

    @PostMapping(value = "getGaugeDetails")
    @ApiOperation(value = "获取治具详细记录")
    public Response<GaugeEntity> getGaugeDetails(@RequestParam("gaugeCode") String gaugeCode) {
        return gaugeService.getGaugeDetails(gaugeCode);
    }

    @PostMapping(value = "addGaugeMaintenance")
    @LogAnnotation
    @ApiOperation(value = "新增治具维修")
    public Response addGaugeMaintenance(@RequestParam("gaugeCode") String gaugeCode) {
        gaugeService.addGaugeMaintenance(gaugeCode);
        return Response.OK_VOID;
    }

    @PostMapping(value = "endGaugeMaintenance")
    @LogAnnotation
    @ApiOperation(value = "结束维修")
    public Response endGaugeMaintenance(@RequestBody @Validated GaugeMaintenanceRecordAddReq gaugeMaintenanceRecordAddReq) {
        // 维修项id
        List<Integer> contentIds = gaugeMaintenanceRecordAddReq.getContentIds();
        GaugeMaintenanceRecordEntity gaugeMaintenanceRecordEntity = gaugeMaintenanceRecordConverter.gaugeMaintenanceRecordDOAddToEntity(gaugeMaintenanceRecordAddReq);
        gaugeService.endGaugeMaintenance(gaugeMaintenanceRecordEntity, contentIds, gaugeMaintenanceRecordAddReq.getFileDetailsEntity());
        return Response.OK_VOID;
    }

    @PostMapping(value = "maintenanceConfirm")
    @LogAnnotation
    @ApiOperation(value = "维修确认")
    public Response maintenanceConfirm(@RequestBody @Validated GaugeMaintenanceConfirmReq gaugeMaintenanceConfirmReq) {
        gaugeService.maintenanceConfirm(gaugeMaintenanceConfirmReq);
        return Response.OK_VOID;
    }

    @PostMapping(value = "addGaugeScrap")
    @LogAnnotation
    @ApiOperation(value = "新增治具报废")
    public Response addGaugeScrap(@RequestParam("gaugeCode") String gaugeCode) {
        gaugeService.addGaugeScrap(gaugeCode);
        return Response.OK_VOID;
    }


    @PostMapping(value = "addGaugeContinuedUse")
    @LogAnnotation
    @ApiOperation(value = "新增治具续用")
    public Response addGaugeContinuedUse(@RequestParam("gaugeCode") String gaugeCode, @RequestParam("continueUseCount") Long continueUseCount) {
        gaugeService.addGaugeContinuedUse(gaugeCode, continueUseCount);
        return Response.OK_VOID;
    }

    @PostMapping(value = "batchHandleUseCount")
    @LogAnnotation
    @ApiOperation(value = "使用次数批量维护")
    public Response batchHandleUseCount(@RequestBody @Validated GaugeBatchReq req) {
        GaugeBatchEntity batchEntity = gaugeConverter.gaugeBatchToEntity(req);
        GaugeBatchHandleEntity handleEntity = gaugeService.batchHandleUseCount(batchEntity);
        return Response.ok(handleEntity);
    }

    @PostMapping(value = "batchHandleUseCountNew")
    @LogAnnotation
    @ApiOperation(value = "(治具报工)使用次数批量维护")
    public Response batchHandleUseCountNew(@RequestBody @Validated GaugeBatchReq req) {
        GaugeBatchEntity batchEntity = gaugeConverter.gaugeBatchToEntity(req);
        GaugeBatchHandleEntity handleEntity = gaugeService.batchHandleUseCountNew(batchEntity);
        if (handleEntity.getFailCount() > 0) {
            return Response.fail(null, handleEntity.getResultInfo().get(0).getMessage());
        }
        return Response.ok(handleEntity);
    }

    @GetMapping(value = "getResumeByGaugeCode")
    @LogAnnotation
    @ApiOperation(value = "获取履历表")
    public Response<GaugeResumeEntity> getResumeByGaugeCode(@RequestParam("gaugeCode") String gaugeCode) {
        return Response.ok(gaugeService.getResumeByGaugeCode(gaugeCode));
    }

    @PostMapping(value = "getProductionCodesByGaugeCode")
    @LogAnnotation
    @ApiOperation(value = "获取治具绑定序列号")
    public Response<List<ProductionCodeDetailEntity>> getProductionCodesByGaugeCode(@RequestParam("gaugeCode") String gaugeCode) {
        return Response.ok(gaugeService.getProductionCodesByGaugeCode(gaugeCode));
    }

    @ApiOperation(value = "3514焊接线校验治具绑定序列号")
    @PostMapping(value = "checkReportPointPosition")
    @LogAnnotation
    public Response<List<ProductionCodeCheckDetailEntity>> checkReportPointPosition(@RequestParam("gaugeCode") String gaugeCode) {
        return Response.ok(gaugeService.checkReportPointPosition(gaugeCode));
    }
}