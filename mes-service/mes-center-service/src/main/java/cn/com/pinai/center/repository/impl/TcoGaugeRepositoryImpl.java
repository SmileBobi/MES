package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.TcoGaugeDO;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeQueryEntity;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.converter.TcoGaugeConverter;
import cn.com.pinai.center.mapper.GaugeMapper;
import cn.com.pinai.center.mapper.TcoGaugeMapper;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.TcoGaugeRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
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

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Repository
public class TcoGaugeRepositoryImpl extends ServiceImpl<TcoGaugeMapper, TcoGaugeDO> implements TcoGaugeRepository {

    @Resource
    private TcoGaugeConverter tcoGaugeConverter;

    @Resource
    private TcoGaugeMapper tcoGaugeMapper;

    @Override
    public boolean del(String gaugeCode) {
        LambdaQueryWrapper<TcoGaugeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoGaugeDO::getGaugeCode, gaugeCode);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean add(TcoGaugeEntity gaugeEntity) {
        TcoGaugeDO gaugeDO = tcoGaugeConverter.entityToDo(gaugeEntity);
        return super.save(gaugeDO);
    }

    @Override
    public boolean edit(TcoGaugeEntity gaugeEntity) {
        LambdaUpdateWrapper<TcoGaugeDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoGaugeDO::getGaugeCode, gaugeEntity.getGaugeCode());
        updateWrapper.set(TcoGaugeDO::getGaugeName, gaugeEntity.getGaugeName());
        updateWrapper.set(TcoGaugeDO::getMaintainCycle,gaugeEntity.getMaintainCycle());
        updateWrapper.set(TcoGaugeDO::getLastMaintainCount,gaugeEntity.getLastMaintainCount());
        updateWrapper.set(TcoGaugeDO::getEstimateMaintainCount,gaugeEntity.getEstimateMaintainCount());
        updateWrapper.set(TcoGaugeDO::getSurplusUseCount,gaugeEntity.getSurplusUseCount());
        return super.update(new TcoGaugeDO(), updateWrapper);
    }

    @Override
    public PageResult<TcoGaugeEntity> pageQuery(TcoGaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoGaugeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeQueryEntity);
        queryWrapper.orderByDesc(TcoGaugeDO::getCreateTime);
        Page<TcoGaugeDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return tcoGaugeConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<TcoGaugeEntity> list(TcoGaugeQueryEntity gaugeQueryEntity) {
        LambdaQueryWrapper<TcoGaugeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeQueryEntity);
        queryWrapper.orderByDesc(TcoGaugeDO::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return tcoGaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public TcoGaugeEntity getEntityByGaugeCode(String gaugeCode) {
        LambdaQueryWrapper<TcoGaugeDO> queryWrapper = Wrappers.lambdaQuery(new TcoGaugeDO());
        queryWrapper.eq(TcoGaugeDO::getGaugeCode, gaugeCode);
        return tcoGaugeConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateStatus(String gaugeCode, Integer status) {
        LambdaUpdateWrapper<TcoGaugeDO> updateWrapper = Wrappers.lambdaUpdate(new TcoGaugeDO());
        updateWrapper.eq(TcoGaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.set(TcoGaugeDO::getStatus, status);
        return super.update(new TcoGaugeDO(), updateWrapper);
    }

    @Override
    public boolean updateGaugeStatus(String gaugeCode, Integer gaugeStatus) {
        LambdaUpdateWrapper<TcoGaugeDO> updateWrapper = Wrappers.lambdaUpdate(new TcoGaugeDO());
        updateWrapper.eq(TcoGaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.set(TcoGaugeDO::getGaugeStatus, gaugeStatus);
        return super.update(new TcoGaugeDO(), updateWrapper);
    }

    @Override
    public boolean increUseNum(String abrasivesCode, int i) {
        LambdaUpdateWrapper<TcoGaugeDO> updateWrapper = Wrappers.lambdaUpdate(new TcoGaugeDO());
        updateWrapper.eq(TcoGaugeDO::getGaugeCode, abrasivesCode);
        updateWrapper.set(TcoGaugeDO::getUpdateTime, new Date());
        updateWrapper.setSql("use_count = use_count + " + i);
        updateWrapper.setSql("surplus_use_count = estimate_maintain_count - use_count");
        return super.update(updateWrapper);
    }

    @Override
    public boolean reduceUseNum(String abrasivesCode, int i) {
        LambdaUpdateWrapper<TcoGaugeDO> updateWrapper = Wrappers.lambdaUpdate(new TcoGaugeDO());
        updateWrapper.eq(TcoGaugeDO::getGaugeCode, abrasivesCode);
        updateWrapper.set(TcoGaugeDO::getUpdateTime, new Date());
        updateWrapper.setSql("use_count = use_count - " + i);
        return super.update(updateWrapper);
    }

    @Override
    public List<TcoGaugeEntity> listAvailable() {
        LambdaQueryWrapper<TcoGaugeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoGaugeDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return tcoGaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<TcoGaugeEntity> getEntityByGaugeCodes(List<String> gaugeCodeList) {
        LambdaQueryWrapper<TcoGaugeDO> queryWrapper = Wrappers.lambdaQuery(new TcoGaugeDO());
        queryWrapper.in(TcoGaugeDO::getGaugeCode, gaugeCodeList);
        return tcoGaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void increaseGaugeUseTimes(List<String> codeList,List<Integer> timesList){
        tcoGaugeMapper.increaseGaugeUseTimes(codeList,timesList);
    }
}