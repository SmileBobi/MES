package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.GaugeFeign;
import cn.com.pinai.center.api.feign.TcoGaugeFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.api.resp.TcoGaugeOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.converter.TcoGaugeConverter;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.center.service.TcoGaugeService;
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
@RequestMapping("/center/tcoGauge")
@Api(tags = "TCO治具管理")
public class TcoGaugeController implements TcoGaugeFeign {

    @Resource
    private TcoGaugeService gaugeService;

    @Resource
    private TcoGaugeConverter gaugeConverter;

    @Resource
    private BatchHelper batchHelper;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated TcoGaugeAddReq gaugeAddReq) {
        TcoGaugeEntity gaugeEntity = gaugeConverter.gaugeDOAddToEntity(gaugeAddReq);
        gaugeService.add(gaugeEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated TcoGaugeEditReq gaugeEditReq) {
        TcoGaugeEntity gaugeEntity = gaugeConverter.gaugeDOEditToEntity(gaugeEditReq);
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
    public Response<PageResult<TcoGaugeOutput>> pageQuery(@RequestBody @Validated TcoGaugePageQueryReq gaugePageQueryReq) {
        TcoGaugeQueryEntity gaugeQueryEntity = gaugeConverter.gaugeDOQueryToEntity(gaugePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugePageQueryReq.getPageIndex(), gaugePageQueryReq.getPageSize());
        PageResult<TcoGaugeEntity> pageResult = gaugeService.pageQuery(gaugeQueryEntity, pageQueryEntity);
        PageResult<TcoGaugeOutput> result = gaugeConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "冶具列表导出")
    public Response<List<TcoGaugeOutput>> queryList(TcoGaugePageQueryReq gaugePageQueryReq) {
        TcoGaugeQueryEntity gaugeQueryEntity = gaugeConverter.gaugeDOQueryToEntity(gaugePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(gaugePageQueryReq.getPageIndex(), gaugePageQueryReq.getPageSize());
        List<TcoGaugeEntity> pageResult = gaugeService.listQuery(gaugeQueryEntity, pageQueryEntity);
        List<TcoGaugeOutput> result = gaugeConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    @ApiOperation(value = "批量审核处理")
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = gaugeConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.TCO_GAUGE.getType(), batchEntity);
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

//    @PostMapping(value = "getGaugeBindNum")
//    @ApiOperation(value = "治具绑定序列号个数")
//    public Response<Integer> getGaugeBindNum(@RequestParam("gaugeCode") String gaugeCode) {
//        GaugeCacheEntity entity = reportMsgCacheService.getGaugeCache(gaugeCode);
//        if(entity==null){
//            return Response.ok(0);
//        }
//        return Response.ok(entity.getProductionCodes().size());
//    }

    @ApiOperation(value = "查找所有已审核的冶具")
    @GetMapping(value = "listAvailableGauge")
    public Response<List<TcoGaugeOutput>> listAvailableGauge() {
        List<TcoGaugeEntity> gaugeEntities = gaugeService.listAvailableGauge( );
        return Response.ok(gaugeConverter.entitiesToOutList(gaugeEntities));
    }
}