package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.ScanCodeReportFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.ScanCodeReportOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.ScanCodeReportConverter;
import cn.com.pinai.center.service.ScanCodeReportService;
import cn.com.pinai.core.annotation.LogAnnotation;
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
 * <p>
 * 扫码报工表 前端控制器
 * </p>
 */
@RestController
@RequestMapping("/center/scanCodeReport")
@Api(tags = "扫码报工")
public class ScanCodeReportController implements ScanCodeReportFeign {

    @Resource
    private ScanCodeReportService scanCodeReportService;
    @Resource
    private ScanCodeReportConverter scanCodeReportConverter;

    @ApiOperation(value = "报工")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated ScanCodeReportReq scanCodeReportReq) {
        ScanCodeReportEntity scanCodeReportEntity = scanCodeReportConverter.scanCodeReportReqToScanCodeReportEntity(scanCodeReportReq);
        scanCodeReportService.add(scanCodeReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "初始化箱号")
    @PostMapping(value = "initPackageCode")
    @LogAnnotation
    public Response<ScanPackageRecordsEntity> initPackageCode(@RequestBody @Validated ScanCodeInitPackageReq scanCodeInitPackageReq) {
        return Response.ok(scanCodeReportService.initPackageCode(scanCodeInitPackageReq));
    }

    @ApiOperation(value = "提前结箱")
    @PostMapping(value = "forwardPackage")
    @LogAnnotation
    public Response<Boolean> forwardPackage(@RequestParam(value ="packageCode") String packageCode) {
        return Response.ok(scanCodeReportService.forwardPackage(packageCode));
    }

    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @LogAnnotation
    public Response<PageResult<ScanCodeReportOutput>> pageQuery(@RequestBody @Validated ScanCodeReportPageQueryReq scanCodeReportPageQueryReq) {
        ScanCodeReportQueryEntity scanCodeReportQueryEntity = scanCodeReportConverter.scanCodeReportDOQueryToEntity(scanCodeReportPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(scanCodeReportPageQueryReq.getPageIndex(), scanCodeReportPageQueryReq.getPageSize());
        PageResult<ScanCodeReportEntity> pageResult = scanCodeReportService.pageQuery(scanCodeReportQueryEntity, pageQueryEntity);
        PageResult<ScanCodeReportOutput> result = scanCodeReportService.pageDataEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询已报工数量")
    @PostMapping(value = "count")
    public Response<Long> count(@RequestBody ScanCodeReportPackageCodeReq scanCodeReportPackageCodeReq) {
        ScanCodeReportPackageCodeEntity scanCodeReportPackageCodeEntity = scanCodeReportConverter.ScanCodeReportPackageToEntity(scanCodeReportPackageCodeReq);
        return Response.ok(scanCodeReportService.count(scanCodeReportPackageCodeEntity));
    }

    @Override
    public Response<List<ScanCodeReportOutput>> queryList(ScanCodeReportPageQueryReq scanCodeReportPageQueryReq) {
        ScanCodeReportQueryEntity materialProduceReportQueryEntity = scanCodeReportConverter.scanCodeReportDOQueryToEntity(scanCodeReportPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(scanCodeReportPageQueryReq.getPageIndex(), scanCodeReportPageQueryReq.getPageSize());
        List<ScanCodeReportEntity> pageResult = scanCodeReportService.queryList(materialProduceReportQueryEntity, pageQueryEntity);
        List<ScanCodeReportOutput> result = scanCodeReportService.entitiesToList(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "解绑箱号")
    @PostMapping(value = "unbind")
    @LogAnnotation
    public Response unbind(@RequestBody ScanCodeReportUnbindReq req) {
        return Response.ok(scanCodeReportService.unbind(req));
    }

}
