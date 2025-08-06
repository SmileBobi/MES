package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.TcoFeedingAdForwardReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.constant.MaterialBatchDeductType;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.converter.TcoFeedingConfirmConverter;
import cn.com.pinai.center.repository.TcoFeedingRepository;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TCO投料服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class TcoFeedingServiceImpl implements TcoFeedingService {

    @Resource
    private TcoFeedingRepository feedingRepository;
    @Resource
    private UserFeign userFeign;
    @Resource
    private MaterialModelComparisonService materialModelComparisonService;
    @Resource
    private TcoFeedingPrintRecordService tcoFeedingPrintRecordService;
    @Resource
    private TcoFeedingConfirmConverter feedingConfirmConverter;
    @Resource
    private TcoFeedingConfirmService tcoFeedingConfirmService;
    @Resource
    private ProductionLineOrderServiceI productionOrderService;
    @Resource
    private MaterialBatchService materialBatchService;
    @Resource
    private ShutdownCleanMaterialService shutdownCleanMaterialService;
    @Resource
    private ProductionLineServiceI productionLineServiceI;

    @Override
    public void add(TcoFeedingEntity tcoFeedingEntity) {
        tcoFeedingEntity.setAddTime(new Date());
        // 判断原材料批次号的长度是否超过规定的长度
        MaterialModelComparisonEntity entity = materialModelComparisonService.detail(tcoFeedingEntity.getShipmentItemNo());
        if (ObjectUtil.isNotNull(entity) && ObjectUtil.isNotNull(entity.getLength())) {
            Assert.isFalse(tcoFeedingEntity.getMaterialCode().length() > entity.getLength(), TcoFeedingRelationResponseCode.LENGTH_LIMIT, entity.getLength());
        }
        // 判断型号与成品料号对应的TCO型号是否一致且是否已审核
        MaterialModelComparisonEntity materialModelComparisonEntity = materialModelComparisonService.getOne(tcoFeedingEntity.getModel(), tcoFeedingEntity.getFinishedProductMaterialCode());
        Assert.notNull(materialModelComparisonEntity, TcoFeedingRelationResponseCode.MODEL_NOT_MATCH);
        Assert.isFalse(!materialModelComparisonEntity.getBillState().equals(CheckStatusType.CHECKED), TcoFeedingRelationResponseCode.MODEL_NOT_CHECK, materialModelComparisonEntity.getBillState());
        feedingRepository.add(tcoFeedingEntity);
    }

    @Override
    public void edit(TcoFeedingEntity tcoFeedingEntity) {
        TcoFeedingEntity one = feedingRepository.getOne(String.valueOf(tcoFeedingEntity.getId()));
        // 当修改后的已消耗数量==修改前的已消耗数量，修改手动拜访数量后，跳过以下验证
        if (!one.getDeductionOfRemainingQuantity().equals(tcoFeedingEntity.getDeductionOfRemainingQuantity())) {
            // 增加验证：如果已打印数量>0提示：存在打印数量不允许直接修改消耗数量
            Assert.isFalse(tcoFeedingEntity.getPrintedQuantity() > 0, TcoFeedingRelationResponseCode.MORE_ZERO);
        }
        // 已消耗数量不能大于领料数
        Assert.isFalse(tcoFeedingEntity.getDeductionOfRemainingQuantity() > tcoFeedingEntity.getCount(), TcoFeedingRelationResponseCode.MORE_COUNT);
        feedingRepository.edit(tcoFeedingEntity);
    }

    @Override
    public void update(TcoFeedingEntity tcoFeedingEntity) {
        feedingRepository.edit(tcoFeedingEntity);
    }

    @Override
    public boolean delete(String id) {
        TcoFeedingEntity entity = feedingRepository.getOne(id);
        Assert.notEquals(entity.getConfirmStatus(), ConfirmStatusEnum.SUCCEED.getStatus(),
                TcoFeedingRelationResponseCode.FEEDING_ERROR_CONFIRM_NOT_DELETE, id);
        return feedingRepository.delete(id);
    }

    @Override
    public PageResult<TcoFeedingEntity> pageQuery(TcoFeedingQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(tcoFeedingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), tcoFeedingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                tcoFeedingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoFeedingEntity> pageResult = feedingRepository.pageQuery(tcoFeedingQueryEntity, pageQueryEntity);
        List<TcoFeedingEntity> data = pageResult.getData();
        for (TcoFeedingEntity entity : data) {
            entity.setSwingTco(entity.getSwingTco() + entity.getHandSwingTco());
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TcoFeedingEntity> getFeedingList(TcoFeedingQueryEntity queryEntity) {
        return feedingRepository.list(queryEntity);
    }

    @Override
    public boolean confirm(String id) {
        TcoFeedingEntity entity = feedingRepository.getOne(id);
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, id);
        Assert.notEquals(entity.getConfirmStatus(), ConfirmStatusEnum.SUCCEED.getStatus(),
                TcoFeedingRelationResponseCode.FEEDING_ERROR_CONFIRM, id);
        return feedingRepository.confirm(id);
    }

    @Override
    public boolean addPrintQuantity(Integer feedingId, Integer count) {
        return feedingRepository.addPrintQuantity(feedingId, count);
    }

    @Override
    public TcoFeedingEntity getOneById(Integer feedingId) {
        return feedingRepository.getOneById(feedingId);
    }

    /**
     * 根据条件获取一条数据
     * @param finishedProductMaterialCode 成品料号
     * @param materialCode 原材料料号
     * @param productionLineId 产线编号
     * @param shipmentItemNo TCO料号
     * @return
     */
    @Override
    public TcoFeedingEntity getOneByConditions(String finishedProductMaterialCode, String materialCode, String productionLineId, String shipmentItemNo) {
        return feedingRepository.getOneByConditions(finishedProductMaterialCode, materialCode, productionLineId, shipmentItemNo);
    }

    @Override
    public void updateCount(TcoFeedingEntity oldFeedingEntity, TcoFeedingEntity newFeedingEntity) {
        feedingRepository.updateCount(oldFeedingEntity, newFeedingEntity);
    }

    @Override
    public void deleteCount(TcoFeedingEntity feedingEntity, Integer count, TcoFeedingConfirmEntity lastEntity) {
        feedingRepository.deleteCount(feedingEntity, count, lastEntity);
    }

    @Override
    public List<TcoFeedingEntity> listByFinishedProductMaterialCode(String finishedProductMaterialCode) {
        return feedingRepository.listByFinishedProductMaterialCode(finishedProductMaterialCode);
    }

    @Override
    public void forward(TcoFeedingAdForwardReq req) {
        TcoFeedingEntity entity = feedingRepository.getOne(String.valueOf(req.getFeedingId()));
        Assert.notNull(entity, DailyStatisticsResponseCode.PRODUCTION_ERROR_NOT_EXISTED, req.getFeedingId());
        // 1.验证结转的TCO料号与选中记录的TCO料号是否一致，不一致 提示：结转成品的TCO料号与选中记录的不一致
        Assert.isFalse(!req.getShipmentItemNo().equals(entity.getShipmentItemNo()), TcoFeedingRelationResponseCode.SHIPMENTITEMNO_NOT_SAME);
        // 2.新增投料：根据原记录的产线、原材料批次号、选中的成品料号、TCO料号新增投料
        // 3.投料数量：选中记录的领料数 - 已消耗数量
        // 4.新增逻辑：新增的投料自动确认，确认人为结转人
        TcoFeedingEntity newEntity = new TcoFeedingEntity();
        newEntity.setOrderId(req.getOrderId());
        ProductionOrderEntity order = productionOrderService.getEntityByOrderId(req.getOrderId());
        newEntity.setOrderQuantity(order == null ? null : order.getPlannedQuantity());
        ProductionLineEntity productionLine = productionLineServiceI.getOneByProductionLineId(req.getProductionLineId());
        newEntity.setProductionLine(productionLine.getName());
        newEntity.setProductionLineId(req.getProductionLineId());
        newEntity.setFinishedProductMaterialCode(req.getFinishedProductMaterialCode());
        newEntity.setShipmentItemNo(req.getShipmentItemNo());
        newEntity.setModel(req.getModel());
        newEntity.setCopperPlateModel(entity.getCopperPlateModel());
        newEntity.setMaterialCode(entity.getMaterialCode());
        // 判断班次（白班：08：00-20：00，夜班是其他时间段）
        if (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) {
            newEntity.setClasses("白班");
        } else {
            newEntity.setClasses("夜班");
        }
        // 结转数量
        newEntity.setCount(entity.getCount() - entity.getDeductionOfRemainingQuantity());
        newEntity.setCreateUser(TokenHelper.getUserId());
        newEntity.setUpdateUser(TokenHelper.getUserId());
        newEntity.setConfirmUser(TokenHelper.getUsername());
        Date time = new Date();
        newEntity.setCreateTime(time);
        newEntity.setUpdateTime(time);
        newEntity.setConfirmTime(time);
        newEntity.setConfirmStatus(ConfirmStatusEnum.SUCCEED.getStatus());
        // 根据选中的判断是否有投料标签，如果有标签 已打印数量：结转的投料标签剩余数量总和
        // 已打印数量
        newEntity.setPrintedQuantity(tcoFeedingPrintRecordService.getResidueCountByFeedingId(req.getFeedingId()));


        // 根据物料编码查询对应的产品批次信息
        MaterialBatchEntity materialBatchEntity = materialBatchService.getOneByCode(newEntity.getFinishedProductMaterialCode());
        Assert.notNull(materialBatchEntity, TcoFeedingRelationResponseCode.MATERIAL_BATCH_NOT_EXIST);
        // 当是否停机清料该字段为是（1）时，新增时需要进行其他验证
        if ("1".equals(materialBatchEntity.getIsShutdown())) {
            this.otherCheck(materialBatchEntity, newEntity);
        }
        // 查询有没有老记录
        TcoFeedingEntity oldFeedingEntity = null;
        // 若该物料是投料标签的话，需根据线别、成品料号、TCO料号、原材料批次号这四个字段进行防呆
        if (MaterialBatchDeductType.RELEASELABEL.equals(materialBatchEntity.getDeductType())) {
            // 根据原材料批次号和成品料号、TCO料号防呆
            oldFeedingEntity = this.getOneByConditions(newEntity.getFinishedProductMaterialCode(), newEntity.getMaterialCode(), newEntity.getProductionLineId(), newEntity.getShipmentItemNo());
        } else {
            // 根据原材料批次号和成品料号防呆
            oldFeedingEntity = this.getOneByConditions(newEntity.getFinishedProductMaterialCode(), newEntity.getMaterialCode(), newEntity.getProductionLineId(), null);
        }
        Integer feedingId = null;
        TcoFeedingEntity feedingEntity = null;
        if (ObjectUtil.isNotNull(oldFeedingEntity)) {
            feedingEntity = oldFeedingEntity;
            // 已存在的话，
            // 更新领料数 = oldFeedingEntity的投料数量 + newFeedingEntity的投料量; 更新oldFeedingEntity的投料记录为未确认状态
            feedingRepository.updateForwardCount(oldFeedingEntity, newEntity);
            feedingId = oldFeedingEntity.getId();
        } else {
            this.add(newEntity);
            if (MaterialBatchDeductType.RELEASELABEL.equals(materialBatchEntity.getDeductType())) {
                feedingEntity = this.getOneByConditions(newEntity.getFinishedProductMaterialCode(), newEntity.getMaterialCode(), newEntity.getProductionLineId(), newEntity.getShipmentItemNo());
            } else {
                feedingEntity = this.getOneByConditions(newEntity.getFinishedProductMaterialCode(), newEntity.getMaterialCode(), newEntity.getProductionLineId(), null);
            }
            feedingId = feedingEntity.getId();
        }

        // 5.如有投料标签打印记录的 将剩余数量大于0的记录 修改其成品料号为结转成品料号（同时修改关联ID）
        tcoFeedingPrintRecordService.updateByFeedingId(feedingEntity, req.getFeedingId());

        // 6.新增投料确认记录（默认已确认）
        TcoFeedingConfirmEntity confirmEntity = feedingConfirmConverter.copyFeeding(newEntity);
        confirmEntity.setFeedingId(feedingEntity.getId());
        tcoFeedingConfirmService.add(confirmEntity);

        // 更新原投料纪录的已消耗数量为领料数
        this.updateDeductionOfRemainingQuantity(entity);
    }

    @Override
    public void updateDeductionOfRemainingQuantity(TcoFeedingEntity entity) {
        feedingRepository.updateDeductionOfRemainingQuantity(entity);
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

    @Override
    public void updateSwingTcoNum(TcoFeedingEntity entity) {
        feedingRepository.updateSwingTcoNum(entity);
    }

    @Override
    public void updateTcoNgCount(TcoFeedingEntity entity) {
        feedingRepository.updateTcoNgCount(entity);
    }

    @Override
    public void updateSwingTco(ShutdownCleanMaterialEntity entity) {
        //查找最新的一条投料记录
        TcoFeedingEntity feedingEntity = feedingRepository.getOneLatest(entity.getFinishedProductMaterialCode(), entity.getShipmentItemNo(), entity.getProductionLineId());
        Assert.isFalse(ObjectUtil.isNull(feedingEntity), TcoFeedingRelationResponseCode.NEW_FEED_NOT_EXIST);
        if (feedingEntity.getSwingTco() > 0) {
            // 将投料那边的摆放数量改成领料数量
            feedingRepository.updateSwingTco(feedingEntity);
        }
    }
}
