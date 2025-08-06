package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoFeedingPrintRecordDO;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordQueryEntity;
import cn.com.pinai.center.converter.TcoFeedingPrintRecordConverter;
import cn.com.pinai.center.mapper.TcoFeedingPrintRecordMapper;
import cn.com.pinai.center.repository.TcoFeedingPrintRecordRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class TcoFeedingPrintRecordRepositoryImpl extends ServiceImpl<TcoFeedingPrintRecordMapper, TcoFeedingPrintRecordDO> implements TcoFeedingPrintRecordRepository {
    @Resource
    private TcoFeedingPrintRecordConverter feedingConverter;

    @Override
    public void add(TcoFeedingPrintRecordEntity TcoFeedingPrintRecordEntity) {
        super.save(feedingConverter.entityToDo(TcoFeedingPrintRecordEntity));
    }

    @Override
    public void edit(TcoFeedingPrintRecordEntity feedingEntity) {
        LambdaUpdateWrapper<TcoFeedingPrintRecordDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingPrintRecordDO feedingDO = feedingConverter.entityToDo(feedingEntity);
        updateWrapper.eq(TcoFeedingPrintRecordDO::getQrCode, feedingDO.getQrCode());
        updateWrapper.set(TcoFeedingPrintRecordDO::getResidueCount, feedingDO.getResidueCount());
        updateWrapper.set(TcoFeedingPrintRecordDO::getDeductionOfRemainingQuantity, feedingDO.getDeductionOfRemainingQuantity());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<TcoFeedingPrintRecordDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(TcoFeedingPrintRecordDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<TcoFeedingPrintRecordEntity> pageQuery(TcoFeedingPrintRecordQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoFeedingPrintRecordDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(TcoFeedingPrintRecordDO::getCreateTime);
        Page<TcoFeedingPrintRecordDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return feedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public TcoFeedingPrintRecordEntity getOne(String id) {
        LambdaQueryWrapper<TcoFeedingPrintRecordDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingPrintRecordDO::getId, id);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean incrementNumber(String id) {
        LambdaUpdateWrapper<TcoFeedingPrintRecordDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoFeedingPrintRecordDO::getId, id);
        updateWrapper.set(TcoFeedingPrintRecordDO::getUpdateTime, new Date());
        updateWrapper.setSql("number = number + " + 1);
        return super.update(updateWrapper);
    }

    @Override
    public TcoFeedingPrintRecordEntity getByQrCode(String qrCode) {
        LambdaQueryWrapper<TcoFeedingPrintRecordDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingPrintRecordDO::getQrCode, qrCode);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean increUseNum(Integer id, Integer i) {
        LambdaUpdateWrapper<TcoFeedingPrintRecordDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingPrintRecordDO());
        updateWrapper.eq(TcoFeedingPrintRecordDO::getId, id);
        updateWrapper.setSql("residue_count = residue_count - " + i);
        updateWrapper.setSql("deduction_of_remaining_quantity = deduction_of_remaining_quantity + " + i);
        return super.update(updateWrapper);
    }

    @Override
    public List<TcoFeedingPrintRecordEntity> getByFeedingId(Integer feedingId) {
        LambdaQueryWrapper<TcoFeedingPrintRecordDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingPrintRecordDO::getFeedingId, feedingId);
        queryWrapper.orderByDesc(TcoFeedingPrintRecordDO::getCreateTime);
        return feedingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void updateByFeedingId(TcoFeedingEntity feedingEntity, Integer feedingId) {
        LambdaUpdateWrapper<TcoFeedingPrintRecordDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingPrintRecordDO());
        updateWrapper.eq(TcoFeedingPrintRecordDO::getFeedingId, feedingId);
        updateWrapper.gt(TcoFeedingPrintRecordDO::getResidueCount, 0); // 剩余数量大于0
        updateWrapper.set(TcoFeedingPrintRecordDO::getFinishedProductMaterialCode, feedingEntity.getFinishedProductMaterialCode());
        updateWrapper.set(TcoFeedingPrintRecordDO::getFeedingId, feedingEntity.getId());
        updateWrapper.set(TcoFeedingPrintRecordDO::getIsForward, "1");
        super.update(updateWrapper);
    }

    @Override
    public boolean updateSwingCount(TcoFeedingPrintRecordEntity entity) {
        LambdaUpdateWrapper<TcoFeedingPrintRecordDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingPrintRecordDO());
        updateWrapper.eq(TcoFeedingPrintRecordDO::getId, entity.getId());
        updateWrapper.set(TcoFeedingPrintRecordDO::getSwingCount, entity.getSwingCount() + 2);
        return super.update(updateWrapper);
    }

    @Override
    public boolean updateNgCount(TcoFeedingPrintRecordEntity entity) {
        LambdaUpdateWrapper<TcoFeedingPrintRecordDO> updateWrapper = Wrappers.lambdaUpdate(new TcoFeedingPrintRecordDO());
        updateWrapper.eq(TcoFeedingPrintRecordDO::getId, entity.getId());
        updateWrapper.set(TcoFeedingPrintRecordDO::getNgCount, entity.getNgCount() + 2);
        return super.update(updateWrapper);
    }
}
