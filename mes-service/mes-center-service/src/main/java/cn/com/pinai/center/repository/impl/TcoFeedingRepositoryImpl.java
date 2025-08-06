package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoFeedingDO;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingQueryEntity;
import cn.com.pinai.center.converter.TcoFeedingConverter;
import cn.com.pinai.center.mapper.TcoFeedingMapper;
import cn.com.pinai.center.repository.TcoFeedingRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.netty.util.internal.StringUtil;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class TcoFeedingRepositoryImpl extends ServiceImpl<TcoFeedingMapper, TcoFeedingDO> implements TcoFeedingRepository {
    @Resource
    private TcoFeedingConverter feedingConverter;

    @Override
    public void add(TcoFeedingEntity tcoFeedingEntity) {
        super.save(feedingConverter.entityToDo(tcoFeedingEntity));
    }

    @Override
    public void edit(TcoFeedingEntity feedingEntity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingDO feedingDO = feedingConverter.entityToDo(feedingEntity);
        updateWrapper.eq(TcoFeedingDO::getId, feedingDO.getId());
        updateWrapper.set(TcoFeedingDO::getDeductionOfRemainingQuantity, feedingDO.getDeductionOfRemainingQuantity());
        updateWrapper.set(TcoFeedingDO::getHandSwingTco, feedingDO.getHandSwingTco());
        updateWrapper.set(TcoFeedingDO::getUpdateUser, TokenHelper.getUserId());
        updateWrapper.set(TcoFeedingDO::getUpdateTime, new Date());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<TcoFeedingDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(TcoFeedingDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<TcoFeedingEntity> pageQuery(TcoFeedingQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoFeedingDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(TcoFeedingDO::getCreateTime);
        Page<TcoFeedingDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return feedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public TcoFeedingEntity getEntity(String materialCode, String finishedProductMaterialCode, String productionLineId) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery(TcoFeedingDO.class);
        queryWrapper.eq(TcoFeedingDO::getMaterialCode, materialCode);
        queryWrapper.eq(TcoFeedingDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        queryWrapper.eq(TcoFeedingDO::getProductionLineId, productionLineId);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<TcoFeedingEntity> list(TcoFeedingQueryEntity feedingQueryEntity) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        queryWrapper.like(TcoFeedingDO::getMaterialCode, feedingQueryEntity.getMaterialCode());
        return feedingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Integer getFeedingCount() {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(new TcoFeedingQueryEntity());
        List<TcoFeedingEntity> feedingList = feedingConverter.dosToEntities(super.list(queryWrapper));
        return feedingList.size() > 0 ? feedingList.size() : 0;
    }

    @Override
    public boolean confirm(String id) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoFeedingDO::getId, id);
        updateWrapper.eq(TcoFeedingDO::getConfirmStatus, ConfirmStatusEnum.FAIL.getStatus());
        updateWrapper.set(TcoFeedingDO::getConfirmStatus, ConfirmStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(TcoFeedingDO::getConfirmUser, TokenHelper.getUsername());
        updateWrapper.set(TcoFeedingDO::getConfirmTime, new Date());
        return super.update(new TcoFeedingDO(), updateWrapper);
    }

    @Override
    public TcoFeedingEntity getOne(String id) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getId, id);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean addPrintQuantity(Integer feedingId, Integer count) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getId, feedingId);
        TcoFeedingEntity tcoFeedingEntity = feedingConverter.doToEntity(super.getOne(queryWrapper));
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoFeedingDO::getId, feedingId);
        updateWrapper.set(TcoFeedingDO::getPrintedQuantity, tcoFeedingEntity.getPrintedQuantity() + count);
        return super.update(new TcoFeedingDO(), updateWrapper);
    }

    @Override
    public TcoFeedingEntity getOneById(Integer feedingId) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getId, feedingId);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public TcoFeedingEntity getOneByConditions(String finishedProductMaterialCode, String materialCode, String productionLineId, String shipmentItemNo) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        queryWrapper.eq(TcoFeedingDO::getMaterialCode, materialCode);
        queryWrapper.eq(TcoFeedingDO::getProductionLineId, productionLineId);
        if (!StringUtil.isNullOrEmpty(shipmentItemNo)) {
            queryWrapper.eq(TcoFeedingDO::getShipmentItemNo, shipmentItemNo);
        }
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public void updateCount(TcoFeedingEntity oldFeedingEntity, TcoFeedingEntity newFeedingEntity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingDO feedingDO = feedingConverter.entityToDo(oldFeedingEntity);
        updateWrapper.eq(TcoFeedingDO::getId, feedingDO.getId());
        updateWrapper.set(TcoFeedingDO::getMaterialCode, newFeedingEntity.getMaterialCode()); // 更新原材料批次号（转成大写）
        updateWrapper.set(TcoFeedingDO::getCount, oldFeedingEntity.getCount() + newFeedingEntity.getCount()); // 更新投料数量
        updateWrapper.set(TcoFeedingDO::getCreateUser, TokenHelper.getUserId()); // 更新投料人
        updateWrapper.set(TcoFeedingDO::getCreateTime, newFeedingEntity.getCreateTime()); // 更新投料时间
        updateWrapper.set(TcoFeedingDO::getUpdateUser, TokenHelper.getUserId()); // 更新修改人
        updateWrapper.set(TcoFeedingDO::getUpdateTime, newFeedingEntity.getCreateTime()); // 更新修改时间
        updateWrapper.set(TcoFeedingDO::getConfirmStatus, newFeedingEntity.getConfirmStatus()); //更新确认状态
        updateWrapper.set(TcoFeedingDO::getConfirmTime, null); //更新确认时间
        updateWrapper.set(TcoFeedingDO::getConfirmUser, null); //更新确认人
        if (!StringUtil.isNullOrEmpty(newFeedingEntity.getOrderId())) {
            updateWrapper.set(TcoFeedingDO::getOrderId, newFeedingEntity.getOrderId()); // 更新订单号,以本次为主
        }
        super.update(updateWrapper);
    }

    @Override
    public void deleteCount(TcoFeedingEntity feedingEntity, Integer count, TcoFeedingConfirmEntity lastEntity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingDO feedingDO = feedingConverter.entityToDo(feedingEntity);
        updateWrapper.eq(TcoFeedingDO::getId, feedingDO.getId());
        updateWrapper.set(TcoFeedingDO::getCount, feedingEntity.getCount() - count); // 更新投料数量
        updateWrapper.set(TcoFeedingDO::getConfirmUser, lastEntity.getConfirmUser()); // 更新确认人
        updateWrapper.set(TcoFeedingDO::getConfirmTime, lastEntity.getConfirmTime()); // 更新确认时间
        updateWrapper.set(TcoFeedingDO::getConfirmStatus, lastEntity.getConfirmStatus()); // 更新确认状态
        super.update(updateWrapper);
    }

    @Override
    public boolean increUseNum(Integer id, int i) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingDO());
        updateWrapper.eq(TcoFeedingDO::getId, id);
        updateWrapper.setSql("deduction_of_remaining_quantity = deduction_of_remaining_quantity + " + i);
        return super.update(updateWrapper);
    }

    @Override
    public TcoFeedingEntity getOneByCondition(String productionLineId, String finishedProductMaterialCode, String shipmentItemNo) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        queryWrapper.eq(TcoFeedingDO::getProductionLineId, productionLineId);
        queryWrapper.eq(TcoFeedingDO::getShipmentItemNo, shipmentItemNo);
        queryWrapper.orderByDesc(TcoFeedingDO::getCreateTime);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<TcoFeedingEntity> listByFinishedProductMaterialCode(String finishedProductMaterialCode) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        return feedingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void updateForwardCount(TcoFeedingEntity oldFeedingEntity, TcoFeedingEntity newFeedingEntity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingDO feedingDO = feedingConverter.entityToDo(oldFeedingEntity);
        updateWrapper.eq(TcoFeedingDO::getId, feedingDO.getId());
        updateWrapper.set(TcoFeedingDO::getCount, oldFeedingEntity.getCount() + newFeedingEntity.getCount()); // 更新投料数量
        updateWrapper.set(TcoFeedingDO::getCreateUser, TokenHelper.getUserId()); // 更新投料人
        updateWrapper.set(TcoFeedingDO::getCreateTime, newFeedingEntity.getCreateTime()); // 更新投料时间
        updateWrapper.set(TcoFeedingDO::getUpdateUser, TokenHelper.getUserId()); // 更新修改人
        updateWrapper.set(TcoFeedingDO::getUpdateTime, newFeedingEntity.getCreateTime()); // 更新修改时间
        updateWrapper.set(TcoFeedingDO::getConfirmStatus, newFeedingEntity.getConfirmStatus()); //更新确认状态
        updateWrapper.set(TcoFeedingDO::getConfirmTime, newFeedingEntity.getCreateTime()); //更新确认时间
        updateWrapper.set(TcoFeedingDO::getConfirmUser, newFeedingEntity.getConfirmUser()); //更新确认人
        super.update(updateWrapper);
    }

    @Override
    public void updateDeductionOfRemainingQuantity(TcoFeedingEntity entity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingDO feedingDO = feedingConverter.entityToDo(entity);
        updateWrapper.eq(TcoFeedingDO::getId, feedingDO.getId());
        updateWrapper.set(TcoFeedingDO::getDeductionOfRemainingQuantity, entity.getCount()); // 更新已消耗数量
        super.update(updateWrapper);
    }

    @Override
    public void updateSwingTcoNum(TcoFeedingEntity entity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingDO());
        updateWrapper.set(TcoFeedingDO::getSwingTco, entity.getSwingTco() + 1);
        updateWrapper.eq(TcoFeedingDO::getId, entity.getId());
        super.update(updateWrapper);
    }

    @Override
    public void updateTcoNgCount(TcoFeedingEntity entity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingDO());
        updateWrapper.set(TcoFeedingDO::getNgCount, entity.getNgCount() + 1);
        updateWrapper.eq(TcoFeedingDO::getId, entity.getId());
        super.update(updateWrapper);
    }

    @Override
    public TcoFeedingEntity getOneLatest(String finishedProductMaterialCode, String shipmentItemNo, String productionLineId) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        queryWrapper.eq(TcoFeedingDO::getProductionLineId, productionLineId);
        queryWrapper.eq(TcoFeedingDO::getShipmentItemNo, shipmentItemNo);
        queryWrapper.orderByDesc(TcoFeedingDO::getCreateTime).last("limit 1");
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public void updateSwingTco(TcoFeedingEntity entity) {
        LambdaUpdateWrapper<TcoFeedingDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingDO());
        updateWrapper.set(TcoFeedingDO::getSwingTco, entity.getCount());
        updateWrapper.eq(TcoFeedingDO::getId, entity.getId());
        super.update(updateWrapper);
    }

    @Override
    public List<TcoFeedingEntity> getListByOrderId(String orderId) {
        LambdaQueryWrapper<TcoFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingDO::getOrderId, orderId);
        queryWrapper.eq(TcoFeedingDO::getConfirmStatus, 1);
        queryWrapper.orderByDesc(TcoFeedingDO::getCreateTime);
        return feedingConverter.dosToEntities(super.list(queryWrapper));
    }
}
