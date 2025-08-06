package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.MarkingBatchReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingPageQueryReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingSuccessReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberMarkingOutput;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.SerialNumberMarkingConverter;
import cn.com.pinai.center.service.SerialNumberMarkingService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.HolidayHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 序列号喷码表 前端控制器
 * </p>
 *
 * @author ljzong
 * @since 2024-01-31 09:23:14
 */
@RestController
@RequestMapping("/center/serialNumberMarking")
@Api(tags = "序列号喷码")
public class SerialNumberMarkingController {

    @Resource
    private SerialNumberMarkingService serialNumberMarkingService;
    @Resource
    private SerialNumberMarkingConverter serialNumberMarkingConverter;

    @ApiOperation(value = "喷码")
    @PostMapping(value = "marking")
    @LogAnnotation
    public Response<List<String>> marking(@RequestBody @Validated SerialNumberMarkingReq req) {
        return Response.ok(serialNumberMarkingService.marking(req.getOrderId(), req.getCount()));
    }

    @ApiOperation(value = "喷码成功")
    @PostMapping(value = "markingSuccess")
    @LogAnnotation
    public Response markingSuccess(@RequestBody @Validated SerialNumberMarkingSuccessReq req) {
        serialNumberMarkingService.updateStatus(req.getSerialNumberList());
        boolean success = serialNumberMarkingService.updateStatus(req.getSerialNumberList());
        return Response.ok(success, success ? BasicDataResponseCode.SERIAL_NUMBER_MARKING_EFFECTUATE : BasicDataResponseCode.SERIAL_NUMBER_MARKING_FAIL);
    }

    @ApiOperation(value = "失效重喷")
    @PostMapping(value = "expireRespray")
    @LogAnnotation
    public Response expireRespray(@RequestBody @Validated MarkingBatchReq req) {
        BatchHandleEntity handleEntity = serialNumberMarkingService.handler(req.getIdentifyingList());
        return Response.ok(handleEntity);
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<SerialNumberMarkingOutput>> pageQuery(@RequestBody @Validated SerialNumberMarkingPageQueryReq
                                                                             SerialNumberMarkingPageQueryReq) {
        SerialNumberMarkingQueryEntity materialBillQueryEntity = serialNumberMarkingConverter.serialNumberMarkingDOQueryToEntity(SerialNumberMarkingPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(SerialNumberMarkingPageQueryReq.getPageIndex(), SerialNumberMarkingPageQueryReq.getPageSize());
        PageResult<SerialNumberMarkingEntity> pageResult = serialNumberMarkingService.pageQuery(materialBillQueryEntity,
                pageQueryEntity);
        PageResult<SerialNumberMarkingOutput> result = serialNumberMarkingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "getHoliday")
    @PostMapping(value = "getHoliday")
    @LogAnnotation
    public Response<Boolean> getHoliday(@RequestParam int year, @RequestParam int month, @RequestParam int day) {
        LocalDate date = LocalDate.of(year,month,day);
        return Response.ok(HolidayHelper.isHoliday(date));
    }
}