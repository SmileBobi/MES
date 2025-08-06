package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.ShutdownCleanMaterialFeign;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialAddReq;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialEditReq;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialQueryReq;
import cn.com.pinai.center.bean.api.resp.ShutdownCleanMaterialOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.converter.ShutdownCleanMaterialConverter;
import cn.com.pinai.center.service.*;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * 停机清料
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "/shutdownCleanMaterial")
@Slf4j
@Api(tags = "停机清料管理")
public class ShutdownCleanMaterialController implements ShutdownCleanMaterialFeign {

    @Resource
    private ShutdownCleanMaterialService shutdownCleanMaterialService;
    @Resource
    private ShutdownCleanMaterialConverter shutdownCleanMaterialConverter;
    @Resource
    private ProductionLineServiceI productionLineServiceI;
    @Resource
    private EquipmentServiceI equipmentServiceI;
    @Resource
    private TcoFeedingConfirmService tcoFeedingConfirmService;
    @Resource
    private TcoFeedingService tcoFeedingService;
    @Resource
    private ShutdownCleanMaterialEquipmentService shutdownCleanMaterialEquipmentService;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addFeeding(@Validated @RequestBody ShutdownCleanMaterialAddReq req) {
        ShutdownCleanMaterialEntity entity = shutdownCleanMaterialConverter.addReqToShutdownCleanMaterial(req);
        // 查询产线
        ProductionLineEntity productionLineEntity = productionLineServiceI.getOneByProductionLineId(entity.getProductionLineId());
        entity.setProductionLineName(productionLineEntity.getName());
        // 查询设备
        EquipmentEntity equipment = equipmentServiceI.getEquipmentByEquipmentId(entity.getEquipmentId());
        entity.setEquipmentName(equipment.getName());
        entity.setStartTime(new Date());
        entity.setEndTime(DateUtil.addMinute(entity.getStartTime(), entity.getShutdownDuration()));
        shutdownCleanMaterialService.add(entity);
        // 当停机清料生成后，将投料那边的摆放数量改成领料数量
        // tcoFeedingService.updateSwingTco(entity);
        // 新增设备停机状态记录
        shutdownCleanMaterialEquipmentService.add(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "getLastFeeding")
    @LogAnnotation
    @ApiOperation(value = "验证最后一次投料是否有余量")
    public Response getLastFeeding(@RequestParam(value = "productionLineId") @NotNull(message = "产线id不能为空") String productionLineId,
                                   @RequestParam(value = "finishedProductMaterialCode") @NotNull(message = "成品料号不能为空") String finishedProductMaterialCode,
                                   @RequestParam(value = "shipmentItemNo") @NotNull(message = "TCO料号不能为空") String shipmentItemNo) {
        //  依据产线、成品料号、TCO料号查询最后一条投料记录
        //  判断剩余可用数量是否大于0  ,if 大于0  提示：该设备中上次投料记录剩余可用数量为251，请确认是否停机清料
        TcoFeedingConfirmEntity confirmEntity = tcoFeedingConfirmService.getOneByCondition(productionLineId, finishedProductMaterialCode, shipmentItemNo);
        Assert.isFalse(ObjectUtil.isNull(confirmEntity), TcoFeedingRelationResponseCode.NEW_FEED_NOT_EXIST);
        TcoFeedingEntity feedingEntity = tcoFeedingService.getOneByConditions(confirmEntity.getFinishedProductMaterialCode(), confirmEntity.getMaterialCode(), confirmEntity.getProductionLineId(), confirmEntity.getShipmentItemNo());
        Assert.isFalse(ObjectUtil.isNull(feedingEntity), TcoFeedingRelationResponseCode.FEED_NOT_EXIST);
        // 剩余可用数量 = 领料数 - 摆放数量 - NG数量
        Integer residuePrintQuantity = feedingEntity.getCount() - feedingEntity.getSwingTco() - feedingEntity.getNgCount();
        // 先暂时改成0，后期还需要改回去
//        Integer residuePrintQuantity = 0;
        return Response.ok(residuePrintQuantity, TcoFeedingRelationResponseCode.CLEAN_MATERIAL);
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateFeeding(@Validated @RequestBody ShutdownCleanMaterialEditReq req) {
        ShutdownCleanMaterialEntity entity = shutdownCleanMaterialConverter.editReqToShutdownCleanMaterial(req);
        shutdownCleanMaterialService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteFeeding(@RequestParam("id") String id) {
        shutdownCleanMaterialService.delete(id);
        return Response.OK_VOID;
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<ShutdownCleanMaterialOutInfo>> pageQuery(@Validated @RequestBody ShutdownCleanMaterialQueryReq req) {
        ShutdownCleanMaterialQueryEntity entity = shutdownCleanMaterialConverter.shutdownCleanMaterialQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<ShutdownCleanMaterialEntity> pageResult = shutdownCleanMaterialService.pageQuery(entity, pageQueryEntity);
        PageResult<ShutdownCleanMaterialOutInfo> page = shutdownCleanMaterialConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @Override
    public Response<List<ShutdownCleanMaterialOutInfo>> queryList(ShutdownCleanMaterialQueryReq req) {
        ShutdownCleanMaterialQueryEntity entity = shutdownCleanMaterialConverter.shutdownCleanMaterialQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        List<ShutdownCleanMaterialEntity> pageResult = shutdownCleanMaterialService.pageQuery(entity, pageQueryEntity).getData();
        List<ShutdownCleanMaterialOutInfo> page = shutdownCleanMaterialConverter.entitiesToOutList(pageResult);
        return Response.ok(page);
    }

}
