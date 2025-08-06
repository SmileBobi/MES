package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.req.YieldTrendQueryReq;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorCensusEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.LaserReportConverter;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.PackageReportConverter;
import cn.com.pinai.center.converter.PressFitReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.service.PreProcessOrderRelationService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.hutool.core.util.ObjectUtil;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
@RestController
@RequestMapping("/center/EsReport")
@Api(tags = "ES报工")
public class ESReportController {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private PreProcessOrderRelationService preProcessOrderRelationService;
    @Resource
    private LaserReportConverter laserReportConverter;
    @Resource
    private PackageReportConverter packageReportConverter;
    @Resource
    private PressFitReportConverter pressFitReportConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response pageQuery(@RequestBody @Validated MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
        materialProduceReportQueryEntity.setNewRecord(0);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = esReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        if (ReportTypeEnum.SOLDERING.getType().equals(queryReq.getReportType())) {
            PageResult<WeldReportOutInfo> result = materialProduceReportService.weldEntityToOutInfo(pageResult);
            List<WeldReportOutInfo> data = result.getData();
            // 去重
            List<String> collect = data.stream().map(WeldReportOutInfo::getOrderId).collect(Collectors.toList());
            List<String> orderIds = collect.stream().distinct().collect(Collectors.toList());
            List<PreProcessOrderRelationOutput> preProcessOrderRelations = preProcessOrderRelationService.listByOrderIds(orderIds);
            for (WeldReportOutInfo weldReportOutInfo : data) {
                List<PreProcessOrderRelationOutput> filterRelation = preProcessOrderRelations.stream().filter(x -> x.getOrderId().equals(weldReportOutInfo.getOrderId())).collect(Collectors.toList());
                if(ObjectUtil.isNotEmpty(filterRelation)){
                    weldReportOutInfo.setCu1(filterRelation.get(0).getCu1());
                    weldReportOutInfo.setCu2(filterRelation.get(0).getCu2());
                    weldReportOutInfo.setCu3(filterRelation.get(0).getCu3());
                    weldReportOutInfo.setCu4(filterRelation.get(0).getCu4());
                    weldReportOutInfo.setCu5(filterRelation.get(0).getCu5());
                    weldReportOutInfo.setCu6(filterRelation.get(0).getCu6());
                    weldReportOutInfo.setCu7(filterRelation.get(0).getCu7());
                }
            }
            return Response.ok(result);
        }
        if (ReportTypeEnum.CCD.getType().equals(queryReq.getReportType())) {
            PageResult<CCDReportOutInfo> result = materialProduceReportService.CCDEntityToOutInfo(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.CRACK.getType().equals(queryReq.getReportType())) {
            PageResult<CrackReportOutInfo> result = materialProduceReportService.crackEntityToOutInfo(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.LASER.getType().equals(queryReq.getReportType())) {
            PageResult<LaserReportOutput> result = laserReportConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.RESISTOR.getType().equals(queryReq.getReportType())) {
            PageResult<ResistanceReportOutput> result = materialProduceReportService.detailsPageQuery(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.PACK.getType().equals(queryReq.getReportType())) {
            PageResult<PackageReportOutInfo> result = packageReportConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.INSPECTION.getType().equals(queryReq.getReportType())) {
            PageResult<InspectionReportOutput> result = materialProduceReportService.inspectionEntityToOutInfo(pageResult);
            return Response.ok(result);
        }

        if (ReportTypeEnum.APPEARANCE.getType().equals(queryReq.getReportType())) {
            PageResult<AppearanceReportOutput> result = materialProduceReportService.appearanceEntityToOutInfo(pageResult);
            return Response.ok(result);
        }

        if (ReportTypeEnum.PRESS.getType().equals(queryReq.getReportType())) {
            PageResult<PressFitReportOutput> result = pressFitReportConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.NTC.getType().equals(queryReq.getReportType())) {
            PageResult<NTCReportOutInfo> result = materialProduceReportService.NTCEntityToOutInfo(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.CHIP.getType().equals(queryReq.getReportType())) {
            PageResult<ChipReportOutInfo> result = materialProduceReportService.ChipEntityToOutInfo(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.SOLDER_PAD.getType().equals(queryReq.getReportType())) {
            PageResult<SolderPadInspectionReportOutput> result = materialProduceReportService.solderEntityToOutInfo(pageResult);
            return Response.ok(result);
        }
        return Response.OK_VOID;
    }

    @ApiOperation(value = "单个查询")
    @PostMapping(value = "getOne")
    public Response getOne(@RequestBody @Validated MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);

        return Response.ok(esReportService.getOne(materialProduceReportQueryEntity));
    }

    @ApiOperation(value = "集合查询")
    @PostMapping(value = "queryList")
    public Response queryList(@RequestBody @Validated MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);

        return Response.ok(esReportService.queryList(materialProduceReportQueryEntity, Boolean.FALSE));
    }

    @ApiOperation(value = "根据箱号查询报工记录")
    @GetMapping(value = "queryListByPackageCode")
    public Response queryListByPackageCode(@RequestParam(value = "packageCode", required = false) String packageCode) {
        return Response.ok(esReportService.queryListByPackageCode(packageCode, Boolean.FALSE));
    }

    @ApiOperation(value = "分组统计")
    @PostMapping(value = "getErrorCensus")
    public Response getErrorCensus(@RequestBody @Validated MaterialProduceReportPageQueryReq queryReq) {
//        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
//            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
//            if (entityByMachineTypeName != null) {
//                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
//            }
//        }
//        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
        ProductionErrorCensusEntity productionErrorCensusEntity = new ProductionErrorCensusEntity();
        return Response.ok(esReportService.getErrorCensus(productionErrorCensusEntity));
    }

    @ApiOperation(value = "去重查询")
    @PostMapping(value = "getMaterialDate")
    public Response getMaterialDate(@RequestBody @Validated MaterialProduceReportPageQueryReq queryReq) {
        return Response.ok(esReportService.getMaterialDate(queryReq.getMaterialCode()));
    }

    @ApiOperation(value = "良率趋势")
    @PostMapping(value = "getYieldTrend")
    public Response getYieldTrend(@RequestBody @Validated YieldTrendQueryReq yieldTrendQueryReq) {
        return Response.ok(esReportService.getYieldTrend(yieldTrendQueryReq));
    }
}