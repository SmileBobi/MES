package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.PullTestDataAddReq;
import cn.com.pinai.center.bean.api.req.PullTestDataEditReq;
import cn.com.pinai.center.bean.api.req.PullTestDataPageQueryReq;
import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.api.resp.PullTestDataOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.PullTestDataConverter;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.PullControlRuleService;
import cn.com.pinai.center.service.PullTestDataService;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.api.excel.ExcelImportPullTestData;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.feign.ExcelImportPullTestDataFeign;
import cn.com.pinai.user.feign.ExcelImportSizeTestDataFeign;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
@RequestMapping(value = "/center/PullTestData")
@Api(tags = "拉力测试数据列表功能")
public class PullTestDataController implements ExcelImportPullTestDataFeign {

    @Resource
    private PullTestDataConverter pullTestDataConverter;
    @Resource
    private PullTestDataService pullTestDataService;
    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;
    @Resource
    private PullControlRuleService pullControlRuleService;
    @Override
    public Response importSingleBatchData(BatchImportRequest<ExcelImportPullTestData> batchImportRequest) {
        List<PullTestDataImportEntity> entities = pullTestDataConverter.importDatasToEntitys(batchImportRequest.getData());
        return pullTestDataService.importSave(entities,batchImportRequest.getImportType());
    }


    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated PullTestDataAddReq pullTestDataAddReq) {
        // 拉力每天每个联合主键最多可以测试5次，超出次数提示：当日提交次数已达上限
        List<PullTestDataEntity> list = pullTestDataService.groupByCreateTime(pullTestDataAddReq.getMaterialCode(), pullTestDataAddReq.getProduceCode(), pullTestDataAddReq.getStandardName());
        Assert.isFalse(list.size() >= 5, ReportResponseCode.TEST_DATA_EXIST);
        // 获取当前时间
        LocalTime now = LocalTime.now();
        Date date = new Date();
        Double max = Collections.max(pullTestDataAddReq.getTestValues());
        Double min = Collections.min(pullTestDataAddReq.getTestValues());
        ProcessRouteEntity processRouteEntity = processRouteService.detail(pullTestDataAddReq.getMaterialCode());
        PrWorkProcedureEntity workProcedureEntity = prWorkProcedureService.getOneByProcessCodeAndWorkProcedureCode(processRouteEntity.getCode(), pullTestDataAddReq.getProduceCode());
        if (ObjectUtil.isNotNull(workProcedureEntity)) {
            pullTestDataAddReq.setProduce(workProcedureEntity.getWorkProcedureName());
        }
        PullControlRuleEntity ruleEntity = pullControlRuleService.getOne(pullTestDataAddReq.getMaterialCode(), pullTestDataAddReq.getProduceCode(), pullTestDataAddReq.getStandardName());
        if (ObjectUtil.isNotNull(ruleEntity)) {
            pullTestDataAddReq.setStandard(ruleEntity.getStandard());
        }
        PullTestDataEntity pullTestDataEntity = pullTestDataConverter.pullTestDataAddToEntity(pullTestDataAddReq);
        pullTestDataEntity.setCategory("拉力");
        pullTestDataEntity.setCreateTime(date);
        pullTestDataEntity.setDateStr(date);
        pullTestDataEntity.setTimeStr(DateUtil.convertFormat(date, "HH:mm"));
        pullTestDataEntity.setMaxValue(max);
        pullTestDataEntity.setMinValue(min);
        pullTestDataEntity.setSumValue(pullTestDataAddReq.getTestValues().stream().mapToDouble(Double::doubleValue).sum());
        pullTestDataEntity.setAverageValue(pullTestDataAddReq.getTestValues().stream().collect(Collectors.summarizingDouble(Double::doubleValue)).getAverage());
        pullTestDataEntity.setRValue(max - min);
        List<PullTestDataEntity> entities = new ArrayList<>();
        for (int i = 0; i < pullTestDataAddReq.getTestValues().size(); i++) {
            PullTestDataEntity entity = ObjectUtil.clone(pullTestDataEntity);
            entity.setTestValue(pullTestDataAddReq.getTestValues().get(i));
            entities.add(entity);
        }
        return Response.ok(pullTestDataService.addBatch(entities));
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated PullTestDataEditReq pullTestDataEditReq) {
        PullTestDataEntity pullTestDataEntity = pullTestDataConverter.pullTestDataEditToEntity(pullTestDataEditReq);
        return Response.ok(pullTestDataService.edit(pullTestDataEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(pullTestDataService.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<PullTestDataOutInfo>> pageQuery(@RequestBody PullTestDataPageQueryReq pullTestDataPageQueryReq) {
        PullTestDataQueryEntity pullTestDataQueryEntity = pullTestDataConverter.pullTestDataQueryToEntity(pullTestDataPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(pullTestDataPageQueryReq.getPageIndex(), pullTestDataPageQueryReq.getPageSize());
        PageResult<PullTestDataEntity> pageResult = pullTestDataService.pageQuery(pullTestDataQueryEntity, pageQueryEntity);
        PageResult<PullTestDataOutInfo> pullTestDataOutInfoPageResult = pullTestDataConverter.pageEntityToPageOut(pageResult);
        return Response.ok(pullTestDataOutInfoPageResult);
    }

    @PostMapping("/pullPreview")
    @ApiOperation(value = "拉力测试数据预览")
    @LogAnnotation
    public Response<TestDataPreviewReturnEntity> pullPreview(@RequestBody @Validated QualitySizeReq qualitySize) {
        return Response.ok(pullTestDataService.pullPreview(qualitySize));
    }

}
