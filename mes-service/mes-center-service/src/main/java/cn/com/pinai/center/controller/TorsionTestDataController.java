package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataAddReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataEditReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TorsionTestDataOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.TorsionTestDataConverter;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.TorsionTestDataService;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.api.excel.ExcelImportTorsionTestData;
import cn.com.pinai.user.feign.ExcelImportSizeTestDataFeign;
import cn.com.pinai.user.feign.ExcelImportTorsionTestDataFeign;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/center/torsionTestData")
@Api(tags = "扭力测试数据列表功能")
public class TorsionTestDataController implements ExcelImportTorsionTestDataFeign {

    @Resource
    private TorsionTestDataConverter torsionTestDataConverter;
    @Resource
    private TorsionTestDataService torsionTestDataService;
    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;

    @Override
    public Response importSingleBatchData(BatchImportRequest<ExcelImportTorsionTestData> batchImportRequest) {
        List<TorsionTestDataImportEntity> entities = torsionTestDataConverter.importDatasToEntitys(batchImportRequest.getData());
        return torsionTestDataService.importSave(entities,batchImportRequest.getImportType());
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated TorsionTestDataAddReq torsionTestDataAddReq) {
        // 判断今天白夜班有没有测试过
        String classes = (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "白班" : "夜班";
        Assert.isFalse(torsionTestDataService.checkRepeatData(torsionTestDataAddReq), ReportResponseCode.TORSION_TEST_DATA_EXIST, classes);
        // 获取当前时间
        Date date = new Date();
        torsionTestDataAddReq.getTestValues().removeIf(s -> s == null || s.toString().trim().isEmpty());
        Double max = Collections.max(torsionTestDataAddReq.getTestValues());
        Double min = Collections.min(torsionTestDataAddReq.getTestValues());
        ProcessRouteEntity processRouteEntity = processRouteService.detail(torsionTestDataAddReq.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(processRouteEntity.getCode(), torsionTestDataAddReq.getProduceCode());
        torsionTestDataAddReq.setProduce(workProcedureEntity.getWorkProcedureName());
        TorsionTestDataEntity torsionTestDataEntity = torsionTestDataConverter.torsionTestDataAddToEntity(torsionTestDataAddReq);
        torsionTestDataEntity.setCategory("扭力");
        torsionTestDataEntity.setCreateTime(date);
        torsionTestDataEntity.setDateStr(date);
        torsionTestDataEntity.setTimeStr(DateUtil.convertFormat(date, "HH:mm"));
        torsionTestDataEntity.setMaxValue(max);
        torsionTestDataEntity.setMinValue(min);
        torsionTestDataEntity.setSumValue(torsionTestDataAddReq.getTestValues().stream().mapToDouble(Double::doubleValue).sum());
        torsionTestDataEntity.setAverageValue(torsionTestDataAddReq.getTestValues().stream().collect(Collectors.summarizingDouble(Double::doubleValue)).getAverage());
        torsionTestDataEntity.setRValue(max - min);
        torsionTestDataEntity.setClasses(classes);
        List<TorsionTestDataEntity> entities = new ArrayList<>();
        for (int i = 0; i < torsionTestDataAddReq.getTestValues().size(); i++) {
            TorsionTestDataEntity entity = ObjectUtil.clone(torsionTestDataEntity);
            entity.setTestValue(torsionTestDataAddReq.getTestValues().get(i));
            entities.add(entity);
        }
        return Response.ok(torsionTestDataService.addBatch(entities));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated TorsionTestDataEditReq torsionTestDataEditReq) {
        TorsionTestDataEntity torsionTestDataEntity = torsionTestDataConverter.torsionTestDataEditToEntity(torsionTestDataEditReq);
        return Response.ok(torsionTestDataService.edit(torsionTestDataEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(torsionTestDataService.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TorsionTestDataOutInfo>> pageQuery(@RequestBody TorsionTestDataPageQueryReq torsionTestDataPageQueryReq) {
        TorsionTestDataQueryEntity TorsionTestDataQueryEntity = torsionTestDataConverter.torsionTestDataQueryToEntity(torsionTestDataPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(torsionTestDataPageQueryReq.getPageIndex(), torsionTestDataPageQueryReq.getPageSize());
        PageResult<TorsionTestDataEntity> pageResult = torsionTestDataService.pageQuery(TorsionTestDataQueryEntity, pageQueryEntity);
        PageResult<TorsionTestDataOutInfo> torsionTestDataOutInfoPageResult = torsionTestDataConverter.pageEntityToPageOut(pageResult);
        return Response.ok(torsionTestDataOutInfoPageResult);
    }

    @PostMapping("/torsionPreview")
    @ApiOperation(value = "扭力测试数据预览")
    @LogAnnotation
    public Response<TestDataPreviewReturnEntity> torsionPreview(@RequestBody @Validated QualitySizeReq qualitySize) {
        return Response.ok(torsionTestDataService.torsionPreview(qualitySize));
    }
}
