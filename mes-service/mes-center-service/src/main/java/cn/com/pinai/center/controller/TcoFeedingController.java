package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.FeedingFeign;
import cn.com.pinai.center.bean.api.req.TcoFeedingAdForwardReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingQueryReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.MaterialBatchDeductType;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.converter.TcoFeedingConfirmConverter;
import cn.com.pinai.center.converter.TcoFeedingConverter;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * TCO投料
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "fedding")
@Slf4j
@Api(tags = "TCO投料管理")
public class TcoFeedingController implements FeedingFeign {

    @Resource
    private TcoFeedingService tcoFeedingService;
    @Resource
    private TcoFeedingConverter feedingConverter;
    @Resource
    private TcoFeedingConfirmService tcoFeedingConfirmService;
    @Resource
    private TcoFeedingConfirmConverter feedingConfirmConverter;

    @Resource
    private ProductionLineServiceI productionLineServiceI;
    @Resource
    private MaterialBatchService materialBatchService;
    @Resource
    private ShutdownCleanMaterialService shutdownCleanMaterialService;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addFeeding(@Validated @RequestBody TcoFeedingAddReq req) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        Date myDate = dateFormat.parse(req.getFeedingTime().replace("Z", "+0000"));
        TcoFeedingEntity newFeedingEntity = feedingConverter.addReqToFeeding(req);
        newFeedingEntity.setCreateTime(myDate);
        // 判断班次（白班：08：00-20：00，夜班是其他时间段）
//        if (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) {
//            entity.setClasses("白班");
//        } else {
//            entity.setClasses("夜班");
//        }
        // 原材料批次号转成大写
        newFeedingEntity.setMaterialCode(newFeedingEntity.getMaterialCode().toUpperCase());
        newFeedingEntity.setConfirmStatus(ConfirmStatusEnum.FAIL.getStatus());
        // 查询产线
        ProductionLineEntity productionLineEntity = productionLineServiceI.getOneByProductionLineId(newFeedingEntity.getProductionLineId());
        newFeedingEntity.setProductionLine(productionLineEntity.getName());

        // 根据物料编码查询对应的产品批次信息
        MaterialBatchEntity materialBatchEntity = materialBatchService.getOneByCode(newFeedingEntity.getFinishedProductMaterialCode());
        Assert.notNull(materialBatchEntity, TcoFeedingRelationResponseCode.MATERIAL_BATCH_NOT_EXIST);
        // 当是否停机清料该字段为是（1）时，新增时需要进行其他验证
        if ("1".equals(materialBatchEntity.getIsShutdown())) {
            otherCheck(materialBatchEntity, newFeedingEntity);
        }
        TcoFeedingEntity oldFeedingEntity = null;
        // 若该物料是投料标签的话，需根据线别、成品料号、TCO料号、原材料批次号这四个字段进行防呆
        if (MaterialBatchDeductType.RELEASELABEL.equals(materialBatchEntity.getDeductType())) {
            // 根据原材料批次号和成品料号、TCO料号防呆
            oldFeedingEntity = tcoFeedingService.getOneByConditions(newFeedingEntity.getFinishedProductMaterialCode(), newFeedingEntity.getMaterialCode(), newFeedingEntity.getProductionLineId(), newFeedingEntity.getShipmentItemNo());
        } else {
            // 根据原材料批次号和成品料号防呆
            oldFeedingEntity = tcoFeedingService.getOneByConditions(newFeedingEntity.getFinishedProductMaterialCode(), newFeedingEntity.getMaterialCode(), newFeedingEntity.getProductionLineId(), null);
        }
        Integer feedingId = null;
        if (ObjectUtil.isNotNull(oldFeedingEntity)) {
            // 已存在的话，
            // 更新领料数 = oldFeedingEntity的投料数量 + newFeedingEntity的投料量; 更新oldFeedingEntity的投料记录为未确认状态
            tcoFeedingService.updateCount(oldFeedingEntity, newFeedingEntity);
            feedingId = oldFeedingEntity.getId();
        } else {
            tcoFeedingService.add(newFeedingEntity);
            TcoFeedingEntity feedingEntity = null;
            if (MaterialBatchDeductType.RELEASELABEL.equals(materialBatchEntity.getDeductType())) {
                feedingEntity = tcoFeedingService.getOneByConditions(newFeedingEntity.getFinishedProductMaterialCode(), newFeedingEntity.getMaterialCode(), newFeedingEntity.getProductionLineId(), newFeedingEntity.getShipmentItemNo());
            } else {
                feedingEntity = tcoFeedingService.getOneByConditions(newFeedingEntity.getFinishedProductMaterialCode(), newFeedingEntity.getMaterialCode(), newFeedingEntity.getProductionLineId(), null);
            }
            feedingId = feedingEntity.getId();
        }
        // 新增投料确认记录
        TcoFeedingConfirmEntity confirmEntity = feedingConfirmConverter.copyFeeding(newFeedingEntity);
        confirmEntity.setFeedingId(feedingId);
        tcoFeedingConfirmService.add(confirmEntity);
        return Response.OK_VOID;
    }

    /**
     * 新增投料前验证
     *
     * @param materialBatchEntity
     * @param feedingEntity
     */
    private void otherCheck(MaterialBatchEntity materialBatchEntity, TcoFeedingEntity feedingEntity) {
        //  1.依据产线、成品料号、TCO料号查询最后一条投料记录
        TcoFeedingConfirmEntity confirmEntity = tcoFeedingConfirmService.getOneByCondition(feedingEntity.getProductionLineId(), null, feedingEntity.getShipmentItemNo());
        if (ObjectUtil.isNotNull(confirmEntity)) {
            //  2.判断最后一次记录的原材料批次号是否与本次投料一致
            if (!feedingEntity.getMaterialCode().equals(confirmEntity.getMaterialCode())) {
                Date nowTime = new Date();
                // 3.依据产线、成品料号、TCO料号查询最后一次的投料到当前投料区间之内的停机清料记录
                List<ShutdownCleanMaterialEntity> shutdownCleanMaterialList = shutdownCleanMaterialService.listByDates(confirmEntity.getCreateTime(), nowTime, feedingEntity.getProductionLineId(), null, feedingEntity.getShipmentItemNo());
                // 判断是否能查到停机清料记录
                // if 否 ;提示：本次投料原材料批次号与上一笔批次号不同，如需使用当前批次物料，请先停机清料！
                Assert.isFalse(CollectionUtil.isEmpty(shutdownCleanMaterialList), TcoFeedingRelationResponseCode.CLEAN_MATERIAL_NOT_SAME);
                // 判断 当前时间 是否小于 停机结束时间
                // if 小于 提示：当前停机清料未结束，请等待停机清料结束
                Assert.isFalse(nowTime.getTime() < shutdownCleanMaterialList.get(0).getEndTime().getTime(), TcoFeedingRelationResponseCode.CLEAN_MATERIAL_NOT_END);
            }
        }
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateFeeding(@Validated @RequestBody TcoFeedingUpdateReq req) {
        TcoFeedingEntity entity = feedingConverter.updateReqToFeeding(req);
        tcoFeedingService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteFeeding(@RequestParam("id") String id) {
        tcoFeedingService.delete(id);
        return Response.OK_VOID;
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoFeedingOutInfo>> pageQuery(@Validated @RequestBody TcoFeedingQueryReq req) {
        TcoFeedingQueryEntity entity = feedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<TcoFeedingEntity> pageResult = tcoFeedingService.pageQuery(entity, pageQueryEntity);
        PageResult<TcoFeedingOutInfo> page = feedingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @Override
    public Response<List<TcoFeedingOutInfo>> queryList(TcoFeedingQueryReq req) {
        TcoFeedingQueryEntity entity = feedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        List<TcoFeedingEntity> pageResult = tcoFeedingService.pageQuery(entity, pageQueryEntity).getData();
        List<TcoFeedingOutInfo> page = feedingConverter.entitiesToOutList(pageResult);
        return Response.ok(page);
    }

    @ApiOperation(value = "确认")
    @PostMapping(value = "confirm")
    public Response audit(@RequestParam(value = "id") String id) {
        tcoFeedingService.confirm(id);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "结转")
    @PostMapping(value = "forward")
    public Response forward(@Validated @RequestBody TcoFeedingAdForwardReq req) {
        tcoFeedingService.forward(req);
        return Response.OK_VOID;
    }

    @PostMapping(value = "listByFinishedProductMaterialCode")
    @ApiOperation(value = "根据成品料号获取所有信息")
    public Response<List<TcoFeedingEntity>> listByFinishedProductMaterialCode(@RequestParam(value = "finishedProductMaterialCode") @NotNull(message = "料号不能为空") String finishedProductMaterialCode) {
        List<TcoFeedingEntity> list = tcoFeedingService.listByFinishedProductMaterialCode(finishedProductMaterialCode);
        return Response.ok(list);
    }

    @PostMapping(value = "getOneByConditions")
    @ApiOperation(value = "根据成品料号、线别、DC获取信息")
    public Response<TcoFeedingEntity> getOneByConditions(@RequestParam(value = "finishedProductMaterialCode") @NotNull(message = "料号不能为空") String finishedProductMaterialCode,
                                                         @RequestParam(value = "productionLine") @NotNull(message = "产线不能为空") String productionLine,
                                                         @RequestParam(value = "materialCode") @NotNull(message = "DC不能为空") String materialCode) {
        ProductionLineEntity productionLineEntity = productionLineServiceI.getOneByName(productionLine);
        TcoFeedingEntity entity = tcoFeedingService.getOneByConditions(finishedProductMaterialCode, materialCode, productionLineEntity.getProductionLineId(), null);
        return Response.ok(entity);
    }

    /**
     * 获取班次
     *
     * @return
     */
    @GetMapping(value = "getClasses")
    public Response<String> getClasses() {
        // 判断班次（白班：08：00-20：00，夜班是其他时间段）
        if (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) {
            return Response.ok("白班");
        } else {
            return Response.ok("夜班");
        }
    }
}
