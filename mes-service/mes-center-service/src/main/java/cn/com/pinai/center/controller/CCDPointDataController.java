package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.CCDPointDataPageQueryReq;
import cn.com.pinai.center.bean.api.req.CCDPointDataReq;
import cn.com.pinai.center.bean.api.resp.CCDPointDataOutput;
import cn.com.pinai.center.bean.entity.CCDPointDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataQueryEntity;
import cn.com.pinai.center.converter.CCDPointDataConverter;
import cn.com.pinai.center.service.CCDPointDataService;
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
 * CCD点位图片替换
 */
@RestController
@RequestMapping("/center/CCDPointData")
@Api(tags = "CCD点位图片替换管理")
public class CCDPointDataController {

    @Resource
    private CCDPointDataService pointDataService;

    @Resource
    private CCDPointDataConverter pointDataConverter;

    @ApiOperation(value = "替换图片")
    @PostMapping(value = "replaceImg")
    @LogAnnotation
    public Response replaceImg(@RequestBody @Validated CCDPointDataReq pointDataAddReq) {
        CCDPointDataEntity pointDataEntity = pointDataConverter.pointDataDOAddToEntity(pointDataAddReq);
        pointDataService.replaceImg(pointDataEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CCDPointDataOutput>> pageQuery(@RequestBody @Validated CCDPointDataPageQueryReq pointDataPageQueryReq) {
        CCDPointDataQueryEntity pointDataQueryEntity = pointDataConverter.pointDataDOQueryToEntity(pointDataPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(pointDataPageQueryReq.getPageIndex(), pointDataPageQueryReq.getPageSize());
        PageResult<CCDPointDataEntity> pageResult = pointDataService.pageQuery(pointDataQueryEntity, pageQueryEntity);
        PageResult<CCDPointDataOutput> result = pointDataConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "查询CCD最新的记录")
    @PostMapping(value = "getLatestCCDRecord")
    @LogAnnotation
    public Response<List<Integer>> getLatestCCDRecord(@RequestParam String materialProductionCode) {
        return Response.ok(pointDataService.getLatestCCDRecord(materialProductionCode));
    }
}