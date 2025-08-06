package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.ProductionErrorConverter;
import cn.com.pinai.center.converter.ProductionLineOrderConverter;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.repository.ReportLockRepository;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CustomSwitchEnum;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * <p>
 * 物料工序报工表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@RestController
@RequestMapping("/center/report")
@Api(tags = "物料产品报工")
public class MaterialProduceReportController {

    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private ProductionLineOrderConverter productionLineOrderConverter;
    @Resource
    private ProductionErrorConverter productionErrorConverter;
    @Resource
    private ReportLockRepository reportLockRepository;


    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated MaterialProduceReportAddReq materialProduceReportAddReq) {
        MaterialProduceReportEntity materialProduceReportEntity = materialProduceReportConverter.materialProduceReportDOAddToEntity(materialProduceReportAddReq);
        materialProduceReportService.add(materialProduceReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated MaterialProduceReportEditReq materialProduceReportEditReq) {
        MaterialProduceReportEntity materialProduceReportEntity = materialProduceReportConverter.materialProduceReportDOEditToEntity(materialProduceReportEditReq);
        materialProduceReportService.edit(materialProduceReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<MaterialProduceReportOutput>> pageQuery(@RequestBody @Validated MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<MaterialProduceReportOutput> result = materialProduceReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "取消报工")
    @PostMapping(value = "cancelReport")
    @LogAnnotation
    public Response cancelReport(@RequestParam("reportId") String reportId) {
        materialProduceReportService.cancelReport(reportId);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "报工追溯")
    @PostMapping(value = "reportRetrospect")
    public Response<List<MaterialProduceReportOutput>> reportRetrospect(@RequestParam("materialProductionCode") @NotBlank(message = "序列号不能为空") String materialProductionCode) {
        //序列号追溯从数据库查询
        List<MaterialProduceReportEntity> list = materialProduceReportService.listDB(materialProductionCode);
        return Response.ok(materialProduceReportService.entitiesToOutList(list));
    }

    @ApiOperation(value = "wms根据序号查找产品箱号")
    @PostMapping(value = "queryPackageCode")
    public Response<List<MaterialProduceReportOutput>> queryPackageCode(@RequestParam("materialProductionCode") @NotBlank(message = "序列号不能为空") String materialProductionCode) {
        //序列号追溯从数据库查询
        List<MaterialProduceReportEntity> list = materialProduceReportService.queryPackageCode(materialProductionCode);
        return Response.ok(materialProduceReportService.entitiesToOutList(list));
    }

    @ApiOperation(value = "焊接报工")
    @PostMapping(value = "weldReport")
    @LogAnnotation
    public Response<MaterialProduceReportOutput> weldReport(@RequestBody @Validated WeldReportReq weldReportReq) {
        //序列号去空格且全部转大写
        weldReportReq.setMaterialProductionCode(weldReportReq.getMaterialProductionCode().toUpperCase());
        ProductWeldReportEntity weldReportEntity = materialProduceReportConverter.weldReportReqToProductWeldReportEntity(weldReportReq);
        TcoLotEntity tcoLotEntity = materialProduceReportConverter.weldReportReqToTcoLotEntity(weldReportReq);
        if (!StringUtils.isNullOrEmpty(tcoLotEntity.getTcoLot2())) {
            Assert.isTrue(!tcoLotEntity.getTcoLot1().equals(tcoLotEntity.getTcoLot2()),
                    ReportResponseCode.TCO_LOT_IS_CONSISTENT);
        }
        if (!StringUtils.isNullOrEmpty(tcoLotEntity.getTcoLot3())) {
            Assert.isTrue(!tcoLotEntity.getTcoLot2().equals(tcoLotEntity.getTcoLot3()),
                    ReportResponseCode.TCO_LOT_IS_CONSISTENT);
        }
        weldReportEntity.setTcoLot(JSON.toJSONString(tcoLotEntity));
        ReportEntity reportEntity = materialProduceReportService.weldReport(weldReportEntity);
        MaterialProduceReportOutput materialProduceReportOutput = materialProduceReportConverter.entityToOut(reportEntity.getCurrentReport());
        materialProduceReportOutput.setOrderInfo(productionLineOrderConverter.entityToOut(reportEntity.getProductionOrder()));
        materialProduceReportOutput.setVoiceNumber(reportEntity.getVoiceNumber());
        return Response.ok(materialProduceReportOutput);
    }

    @ApiOperation(value = "产线产出明细")
    @PostMapping(value = "outputDetail")
    public Response productOutputDetail(@RequestBody ProductOutPutDetailReq detail) {
        return Response.ok(materialProduceReportService.productOutDetail(detail));
    }

    @ApiOperation(value = "工序NG趋势")
    @PostMapping(value = "produceNgYield")
    public Response produceNgYield(@RequestBody @Validated ProcessNgYieldQueryReq req) {
        return Response.ok(materialProduceReportService.produceNgYield(req));
    }

    @ApiOperation(value = "工序产量统计")
    @PostMapping(value = "ProcedureYieldQuery")
    @LogAnnotation
    public Response<List<ProcedureYieldOutInfo>> procedureYieldQuery(@RequestBody ProcedureYieldQueryReq params) {
        return Response.ok(materialProduceReportService.procedureYieldQuery(params));
    }

    @ApiOperation(value = "锁定报工")
    @PostMapping(value = "reportLocked")
    @LogAnnotation
    public Response reportLocked(@RequestBody @Validated ReportLockedReq req) {
        // 查找该产品是否已过包装站
        MaterialProduceReportEntity entity = materialProduceReportService.getOneByReportId(req.getReportId());
        entity = materialProduceReportService.productionCodeQueryReport(entity.getMaterialProductionCode());
        if (ObjectUtil.isNotNull(entity) && !StringUtils.isNullOrEmpty(entity.getPackageCode())) {
            Assert.isNull(entity, ReportResponseCode.ALREADY_PACK, entity.getPackageCode());
        }
        MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
        materialProduceReportEntity.setReportId(req.getReportId());
        if (ReportLockStateEnum.LOCKED.getState().equals(req.getReportLock())) {
            materialProduceReportEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
        } else {
            materialProduceReportEntity.setReportLock(ReportLockStateEnum.LOCKED.getState());
        }
        if(entity!=null){
            materialProduceReportEntity.setMaterialProductionCode(entity.getMaterialProductionCode());
        }
        materialProduceReportService.edit(materialProduceReportEntity);
        return Response.OK_VOID;
    }


    @ApiOperation(value = "锁定CCD报工")
    @PostMapping(value = "reportLockedCcd")
    @LogAnnotation
    public Response reportLockedCcd(@RequestBody @Validated ReportLockedCcdReq req) {
        // 查找该产品是否已过包装站
        MaterialProduceReportEntity entity = materialProduceReportService.productionCodeQueryReport(req.getMaterialProductionCode());
        if (ObjectUtil.isNotNull(entity) && !StringUtils.isNullOrEmpty(entity.getPackageCode())) {
            Assert.isNull(entity, ReportResponseCode.ALREADY_PACK, entity.getPackageCode());
        }
        MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
        materialProduceReportEntity.setMaterialProductionCode(req.getMaterialProductionCode());
        materialProduceReportEntity.setReportType(ReportTypeEnum.CCD.getType());
        if (ReportLockStateEnum.LOCKED.getState().equals(req.getReportLock())) {
            materialProduceReportEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
        } else {
            materialProduceReportEntity.setReportLock(ReportLockStateEnum.LOCKED.getState());
        }

        materialProduceReportService.editReportLockStatus(materialProduceReportEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "报工异常编码校验")
    @PostMapping(value = "ngReasonCheck")
    @LogAnnotation
    public Response ngReasonCheck(@RequestBody @Validated NgReasonCheckReq req) {
        materialProduceReportService.ngReasonCheck(req);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "生产异常统计")
    @PostMapping(value = "productionErrorCensus")
    @LogAnnotation
    public Response<List<ProductionErrorCensusOutInfo>> productionErrorCensus(@RequestBody ProductionErrorCensusReq params) {
        return Response.ok(materialProduceReportService.productionErrorCensus(productionErrorConverter.ErrorCensusReqToEntity(params)));
    }

    @ApiOperation(value = "激光焊接报工")
    @PostMapping(value = "laserReport")
    @LogAnnotation
    public Response laserReport(@RequestBody LaserReportReq laserReportReq) {
        ProductLaserReportEntity laserReportEntity = materialProduceReportConverter.laserReportReqToProductLaserReportEntity(laserReportReq);
        return materialProduceReportService.laserReport(laserReportEntity);
    }

    @ApiOperation(value = "激光焊接报工初始化")
    @PostMapping(value = "initLaserReport")
    @LogAnnotation
    public Response<InitLaserReportOutput> initLaserReport(@RequestBody InitLaserReportReq initLaserReportReq) {
        InitLaserReportEntity initLaserReportEntity = materialProduceReportConverter.initLaserReportReqToEntity(initLaserReportReq);
        return Response.ok(materialProduceReportService.initLaserReport(initLaserReportEntity));
    }


    @ApiOperation(value = "分临时表数据")
    @PostMapping(value = "shardingTempData")
    @LogAnnotation
    public Response shardingTempData() {
        materialProduceReportService.shardingTempData();
        return Response.OK_VOID;
    }

    @ApiOperation(value = "获取临时表数据量")
    @PostMapping(value = "getCountOfTempData")
    @LogAnnotation
    public Response getCountOfTempData() {
        return Response.ok(materialProduceReportService.getCountOfTempData());
    }

    @ApiOperation(value = "总检报工")
    @PostMapping(value = "inspectionReport")
    @LogAnnotation
    public Response inspectionReport(@RequestBody InspectionReportReq inspectionReportReq) {
        ProductInspectionReportEntity inspectionReportEntity = materialProduceReportConverter.inspectionReportReqToEntity(inspectionReportReq);
        return materialProduceReportService.inspectionReport(inspectionReportEntity);
    }

    @ApiOperation(value = "总检报工初始化")
    @PostMapping(value = "initInspectionReport")
    @LogAnnotation
    public Response<InitInspectionReportOutput> initInspectionReport(@RequestBody InitInspectionReportReq initInspectionReportReq) {
        InitInspectionReportEntity inspectionReportEntity = materialProduceReportConverter.initInspectionReportReqToEntity(initInspectionReportReq);
        return Response.ok(materialProduceReportService.initInspectionReport(inspectionReportEntity));
    }

    @ApiOperation(value = "外观总检报工")
    @PostMapping(value = "appearanceReport")
    @LogAnnotation
    public Response appearanceReport(@RequestBody AppearanceReportReq appearanceReportReq) {
        ProductAppearanceReportEntity appearanceReportEntity = materialProduceReportConverter.appearanceReportReqToEntity(appearanceReportReq);
        return materialProduceReportService.appearanceReport(appearanceReportEntity);
    }

    @ApiOperation(value = "外观总检报工初始化")
    @PostMapping(value = "initAppearanceReport")
    @LogAnnotation
    public Response<InitAppearanceReportOutput> initAppearanceReport(@RequestBody InitAppearanceReportReq appearanceReportReq) {
        InitAppearanceReportEntity appearanceReportEntity = materialProduceReportConverter.initAppearanceReportReqToEntity(appearanceReportReq);
        return Response.ok(materialProduceReportService.initAppearanceReport(appearanceReportEntity));
    }

    /**
     * 给Ng数据维护异常编码，异常原因
     */
    @ApiOperation(value = "报工异常编码维护")
    @PostMapping(value = "setUpErrorCode")
    @LogAnnotation
    public Response<String> setUpErrorCode(@RequestBody MaterialErrorInfoReq materialErrorInfoReq) {
        return Response.ok(materialProduceReportService.setUpErrorCode(materialErrorInfoReq));
    }

    @ApiOperation(value = "获取报工72小时校验开关")
    @GetMapping(value = "getTimeSwitch")
    @LogAnnotation
    public Response<CustomSwitchEntity> getTimeSwitch() {
        return Response.ok(materialProduceReportService.getTimeSwitch(CustomSwitchEnum.报工72H校验开关.getCategory()));
    }

    @ApiOperation(value = "修改报工72小时校验开关")
    @PostMapping(value = "editTimeSwitch")
    @LogAnnotation
    public Response<Boolean> editTimeSwitch(@RequestParam("status") String status) {
        return Response.ok(materialProduceReportService.editTimeSwitch(CustomSwitchEnum.报工72H校验开关.getCategory(), status));
    }

    /**
     * 包装站增加图片信息
     *
     * @param materialProduceReportAddReq
     */
    @ApiOperation(value = "批量增加包装工站图片")
    @PostMapping(value = "addPackPicture")
    @LogAnnotation
    public Response add(@RequestBody @Validated MaterialProduceReportAddPictureReq materialProduceReportAddReq) {
        for (String materialProductionCode : materialProduceReportAddReq.getMaterialProductionCodes()) {
            MaterialProduceReportAddReq req = new MaterialProduceReportAddReq();
            req.setMaterialProductionCode(materialProductionCode);
            req.setExtraInfo(materialProduceReportAddReq.getExtraInfo());
            req.setReportType(ReportTypeEnum.PACK.getType());
            materialProduceReportService.addPackPicture(req);
        }
        return Response.OK_VOID;
    }

    /**
     * 通过序列号解锁报工主表，锁定表
     */
    @ApiOperation(value = "序列号解锁")
    @GetMapping(value = "unLockReport")
    @LogAnnotation
    public Response unlockReport(@RequestParam("materialProductionCode") String materialProductionCode) {
        //解锁主表
        materialProduceReportService.unLockReport(materialProductionCode);
        //解锁锁定表
        reportLockRepository.delReportLock(materialProductionCode);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "指定删除序列号工站信息")
    @PostMapping(value = "deleteReportType")
    public Response<Boolean> deleteReportType(@RequestBody @Validated MaterialProduceReportDeleteReq req) {
        boolean isDelete = materialProduceReportService.deleteReportType(req);
        if (isDelete){
            return Response.OK_VOID;
        }else{
            return Response.fail("400000", "该序列号已有包装信息，无法删除！");
        }
    }
}
