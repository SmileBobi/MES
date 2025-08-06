package cn.com.pinai.center.controller;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.cache.RedisCacheManager;
import cn.com.pinai.center.api.feign.PackageReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.req.PackageRecordsGenerateReq;
import cn.com.pinai.center.bean.api.req.PackageReportReq;
import cn.com.pinai.center.bean.api.resp.MaterialProduceReportOutput;
import cn.com.pinai.center.bean.api.resp.PackageReportOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.PackageRecordsConverter;
import cn.com.pinai.center.converter.PackageReportConverter;
import cn.com.pinai.center.converter.ProductionLineOrderConverter;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/center/report")
@Api(tags = "包装报工")
public class PackageReportController implements PackageReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ProductionLineOrderConverter productionLineOrderConverter;
    @Resource
    private PackageReportConverter packageReportConverter;
    @Resource
    private PackageRecordsConverter packageRecordsConverter;
    @Resource
    private RedisCacheManager redisCacheManager;
    @Resource
    private MesCustomMaterialComparisonService customMaterialComparisonService;
    @Resource
    private PackageRecordsService packageRecordsService;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;

    @ApiOperation(value = "包装报工")
    @PostMapping(value = "packageReport")
    @LogAnnotation
    public Response<MaterialProduceReportOutput> packageReport(@RequestBody PackageReportReq packageReportReq) {
        PackageReportEntity packageReportEntity = materialProduceReportConverter.packageReportReqToEntity(packageReportReq);
        ReportEntity reportEntity = materialProduceReportService.packageReport(packageReportEntity);
        MaterialProduceReportOutput materialProduceReportOutput = materialProduceReportConverter.entityToOut(reportEntity.getCurrentReport());
        materialProduceReportOutput.setOrderInfo(productionLineOrderConverter.entityToOut(reportEntity.getProductionOrder()));
        materialProduceReportOutput.setPackageRecordsOutput(packageRecordsConverter.entityToOut(reportEntity.getPackageRecordsEntity()));
        return Response.ok(materialProduceReportOutput);
    }

    @ApiOperation(value = "包装报工校验")
    @PostMapping(value = "packageReportCheck")
    @LogAnnotation
    public Response<Boolean> packageReportCheck(@RequestBody PackageReportReq packageReportReq) {
        PackageReportEntity packageReportEntity = materialProduceReportConverter.packageReportReqToEntity(packageReportReq);
        boolean check= materialProduceReportService.packageReportCheck(packageReportEntity);
        return Response.ok(check);
    }

    @Override
    @ApiOperation(value = "包装报工分页查询")
    @PostMapping(value = "packagePageQuery")
    public Response<PageResult<PackageReportOutInfo>> pageQuery(MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<PackageReportOutInfo> result = packageReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "包装报工导出")
    public Response<List<PackageReportOutInfo>> queryList(MaterialProduceReportPageQueryReq queryReq) {
//        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
//        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
//        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
//        List<MaterialProduceReportEntity> pageResult = materialProduceReportService.queryList(materialProduceReportQueryEntity, pageQueryEntity);
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
//        List<MaterialProduceReportEntity> pageResult = esReportService.queryList(materialProduceReportQueryEntity,Boolean.TRUE);
//        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
//        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
//        List<MaterialProduceReportEntity> pageResult = materialProduceReportService.queryList(materialProduceReportQueryEntity,pageQueryEntity);
        List<MaterialProduceReportEntity> pageResult = new ArrayList<>();
        // 导出数量为50w,超出50w不让导
        int pageSize = 100000;
        int searchCount = 0;
        for (int pageIndex = 0; pageIndex < 5; pageIndex++) {
            searchCount = pageSize * pageIndex + pageSize;
            List<MaterialProduceReportEntity> materialProduceReportEntities = esReportService.queryExportList(materialProduceReportQueryEntity, pageIndex, pageSize);
            pageResult.addAll(materialProduceReportEntities);
            if (pageResult.size() < searchCount) {
                break;
            }
        }
        List<PackageReportOutInfo> result = packageReportConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "最新包装完成的数量")
    @PostMapping(value = "packageOrderLatestStat")
    public Response<PackageOrderLatestStatEntity> getOrderLatestQuantity(@RequestParam("machineTypeId") @NotBlank(message = "机种编号不能为空") String machineTypeId) {
        PackageOrderLatestStatEntity statEntity = (PackageOrderLatestStatEntity) redisCacheManager.get(CacheKeyPrefixEnum.ORDER_LATEST_STAT.getPrefix() + machineTypeId);
        return Response.ok(statEntity);
    }

    @ApiOperation(value = "获取本箱中第一个产品的报工信息")
    @PostMapping(value = "getFirstProductionByPackageCode")
    public Response<ReportEntity> getFirstProductionByPackageCode(@RequestParam("packageCode") @NotBlank(message = "包装箱号不能为空") String packageCode) throws ParseException {
        ReportEntity reportEntity = new ReportEntity();
        MaterialProduceReportEntity currentReport = materialProduceReportService.getFirstProductionByPackageCode(packageCode);
        // 根据产品喷码规则获取喷码日期（2101、1907、1908的规则）
        Date date = customMaterialComparisonService.getDateByProductionCode(currentReport.getMaterialProductionCode(), currentReport.getMaterialCode());
        currentReport.setCreateTime(date);
        reportEntity.setCurrentReport(currentReport);
        PackageRecordsEntity packageRecordsEntity = packageRecordsService.getRecordsByPackageCode(currentReport.getPackageCode());
        reportEntity.setPackageRecordsEntity(packageRecordsEntity);
        return Response.ok(reportEntity);
    }

    @ApiOperation(value = "生成包装箱号")
    @PostMapping(value = "generatorPackageRecords")
    @LogAnnotation
    public Response<String> generatorPackageRecords(@RequestBody @Validated PackageRecordsGenerateReq packageRecordsGenerateReq) {
        PackageRecordsGenerateEntity entity = materialProduceReportConverter.packageRecordsGenerateReqToEntity(packageRecordsGenerateReq);
        return Response.ok(packageRecordsService.generatorPackageRecords(entity));
    }
}
