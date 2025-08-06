package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.GaugeFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.api.resp.GaugeUseOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.GaugeReviewConverter;
import cn.com.pinai.center.converter.GaugeMaintenanceRecordConverter;
import cn.com.pinai.center.service.GaugeMaintenanceRecordService;
import cn.com.pinai.center.service.GaugeReviewService;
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
 * @author junhe
 * @since 2022-03-05 11:35:07
 */
@RestController
@RequestMapping("/center/gaugeReview")
@Api(tags = "治具审核管理")
public class GaugeReviewController{

    @Resource
    private GaugeReviewService gaugeReviewService;

    @Resource
    private GaugeReviewConverter gaugeReviewConverter;




    @PostMapping(value = "gaugeReview")
    @LogAnnotation
    @ApiOperation(value = "治具审核处理")
    public Response gaugeReview(@RequestBody @Validated GaugeReviewReq req) {
        GaugeReviewEntity gaugeReviewEntity = gaugeReviewConverter.gaugeReviewReqToEntity(req);
        gaugeReviewService.review(gaugeReviewEntity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "getGaugeReviewsByGaugeCode")
    @LogAnnotation
    @ApiOperation(value = "根据治具编码获取治具三方审核状态")
    public Response<List<GaugeReviewEntity>> getGaugeReviewsByGaugeCode(@RequestParam("gaugeCode") String gaugeCode) {
        List<GaugeReviewEntity> gaugeReviewEntities = gaugeReviewService.getGaugeReviewsByGaugeCode(gaugeCode);
        return Response.ok(gaugeReviewEntities);
    }


}