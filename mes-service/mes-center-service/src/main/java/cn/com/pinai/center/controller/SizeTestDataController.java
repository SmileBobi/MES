package cn.com.pinai.center.controller;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.api.req.SizeTestDataAddReq;
import cn.com.pinai.center.bean.api.req.SizeTestDataEditReq;
import cn.com.pinai.center.bean.api.req.SizeTestDataPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SizeTestDataOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.SizeTestDataConverter;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.SizeTestDataService;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.feign.ExcelImportMaterialFeign;
import cn.com.pinai.user.feign.ExcelImportSizeTestDataFeign;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.math3.geometry.spherical.oned.ArcsSet;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/center/sizeTestData")
@Api(tags = "尺寸测试数据列表功能")
public class SizeTestDataController implements ExcelImportSizeTestDataFeign {

    @Resource
    private SizeTestDataConverter sizeTestDataConverter;
    @Resource
    private SizeTestDataService sizeTestDataService;
    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;

    @Override
    public Response importSingleBatchData(BatchImportRequest<ExcelImportSizeTestData> batchImportRequest) {
        List<SizeTestDataImportEntity> entities = sizeTestDataConverter.importDatasToEntitys(batchImportRequest.getData());
        return sizeTestDataService.importSave(entities,batchImportRequest.getImportType());
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated SizeTestDataAddReq sizeTestDataAddReq) {
        // 尺寸每天每个联合主键最多可以测试两次，超出次数提示：当日提交次数已达上限
        List<SizeTestDataEntity> list = sizeTestDataService.groupByCreateTime(sizeTestDataAddReq.getMaterialCode(), sizeTestDataAddReq.getProduceCode(), sizeTestDataAddReq.getStandard());
        Assert.isFalse(list.size() >= 2, ReportResponseCode.TEST_DATA_EXIST);
        // 获取当前时间
        LocalTime now = LocalTime.now();
        Date date = new Date();
        Double max = Collections.max(sizeTestDataAddReq.getTestValues());
        Double min = Collections.min(sizeTestDataAddReq.getTestValues());
        ProcessRouteEntity processRouteEntity = processRouteService.detail(sizeTestDataAddReq.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(processRouteEntity.getCode(), sizeTestDataAddReq.getProduceCode());
        sizeTestDataAddReq.setProduce(workProcedureEntity.getWorkProcedureName());
        SizeTestDataEntity sizeTestDataEntity = sizeTestDataConverter.sizeTestDataAddToEntity(sizeTestDataAddReq);
        sizeTestDataEntity.setCategory("尺寸");
        sizeTestDataEntity.setCreateTime(date);
        sizeTestDataEntity.setDateStr(date);
        sizeTestDataEntity.setTimeStr(DateUtil.convertFormat(date, "HH:mm"));
        sizeTestDataEntity.setMaxValue(max);
        sizeTestDataEntity.setMinValue(min);
        sizeTestDataEntity.setSumValue(sizeTestDataAddReq.getTestValues().stream().mapToDouble(Double::doubleValue).sum());
        sizeTestDataEntity.setAverageValue(sizeTestDataAddReq.getTestValues().stream().collect(Collectors.summarizingDouble(Double::doubleValue)).getAverage());
        sizeTestDataEntity.setRValue(max - min);
        List<SizeTestDataEntity> entities = new ArrayList<>();
        for (int i = 0; i < sizeTestDataAddReq.getTestValues().size(); i++) {
            SizeTestDataEntity entity = ObjectUtil.clone(sizeTestDataEntity);
            entity.setTestValue(sizeTestDataAddReq.getTestValues().get(i));
            entities.add(entity);
        }
        return Response.ok(sizeTestDataService.addBatch(entities));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated SizeTestDataEditReq sizeTestDataEditReq) {
        SizeTestDataEntity sizeTestDataEntity = sizeTestDataConverter.sizeTestDataEditToEntity(sizeTestDataEditReq);
        return Response.ok(sizeTestDataService.edit(sizeTestDataEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(sizeTestDataService.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<SizeTestDataOutInfo>> pageQuery(@RequestBody SizeTestDataPageQueryReq sizeTestDataPageQueryReq) {
        SizeTestDataQueryEntity SizeTestDataQueryEntity = sizeTestDataConverter.sizeTestDataQueryToEntity(sizeTestDataPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(sizeTestDataPageQueryReq.getPageIndex(), sizeTestDataPageQueryReq.getPageSize());
        PageResult<SizeTestDataEntity> pageResult = sizeTestDataService.pageQuery(SizeTestDataQueryEntity, pageQueryEntity);
        PageResult<SizeTestDataOutInfo> sizeTestDataOutInfoPageResult = sizeTestDataConverter.pageEntityToPageOut(pageResult);
        return Response.ok(sizeTestDataOutInfoPageResult);
    }

    @PostMapping("/sizePreview")
    @ApiOperation(value = "尺寸测试数据预览")
    @LogAnnotation
    public Response<TestDataPreviewReturnEntity> sizePreview(@RequestBody @Validated QualitySizeReq qualitySize) {
        return Response.ok(sizeTestDataService.sizePreview(qualitySize));
    }
}
