package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ShutdownCleanMaterialDO;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialQueryEntity;
import cn.com.pinai.center.converter.ShutdownCleanMaterialConverter;
import cn.com.pinai.center.mapper.ShutdownCleanMaterialMapper;
import cn.com.pinai.center.repository.ShutdownCleanMaterialRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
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
public class ShutdownCleanMaterialRepositoryImpl extends ServiceImpl<ShutdownCleanMaterialMapper, ShutdownCleanMaterialDO> implements ShutdownCleanMaterialRepository {
    @Resource
    private ShutdownCleanMaterialConverter shutdownCleanMaterialConverter;

    @Override
    public void add(ShutdownCleanMaterialEntity shutdownCleanMaterialEntity) {
        shutdownCleanMaterialEntity.setCreateTime(shutdownCleanMaterialEntity.getStartTime());
        shutdownCleanMaterialEntity.setUpdateTime(shutdownCleanMaterialEntity.getStartTime());
        super.save(shutdownCleanMaterialConverter.entityToDo(shutdownCleanMaterialEntity));
    }

    @Override
    public void edit(ShutdownCleanMaterialEntity shutdownCleanMaterialEntity) {
        LambdaUpdateWrapper<ShutdownCleanMaterialDO> updateWrapper = Wrappers.lambdaUpdate();
        ShutdownCleanMaterialDO feedingDO = shutdownCleanMaterialConverter.entityToDo(shutdownCleanMaterialEntity);
        updateWrapper.eq(ShutdownCleanMaterialDO::getId, feedingDO.getId());
        updateWrapper.set(ShutdownCleanMaterialDO::getEquipmentName, shutdownCleanMaterialEntity.getEquipmentName());
        updateWrapper.set(ShutdownCleanMaterialDO::getProductionLineId, shutdownCleanMaterialEntity.getProductionLineId());
        updateWrapper.set(ShutdownCleanMaterialDO::getFinishedProductMaterialCode, shutdownCleanMaterialEntity.getFinishedProductMaterialCode());
        updateWrapper.set(ShutdownCleanMaterialDO::getShipmentItemNo, shutdownCleanMaterialEntity.getShipmentItemNo());
        updateWrapper.set(ShutdownCleanMaterialDO::getShutdownDuration, shutdownCleanMaterialEntity.getShutdownDuration());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<ShutdownCleanMaterialDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ShutdownCleanMaterialDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<ShutdownCleanMaterialEntity> pageQuery(ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ShutdownCleanMaterialDO> wrapper = MybatisQueryHelper.buildQueryWrapper(shutdownCleanMaterialQueryEntity);
        wrapper.orderByDesc(ShutdownCleanMaterialDO::getCreateTime);
        Page<ShutdownCleanMaterialDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return shutdownCleanMaterialConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public List<ShutdownCleanMaterialEntity> list(ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryEntity) {
        LambdaQueryWrapper<ShutdownCleanMaterialDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(shutdownCleanMaterialQueryEntity);
        return shutdownCleanMaterialConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public ShutdownCleanMaterialEntity getOneById(Integer feedingId) {
        LambdaQueryWrapper<ShutdownCleanMaterialDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShutdownCleanMaterialDO::getId, feedingId);
        return shutdownCleanMaterialConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ShutdownCleanMaterialEntity> listByDates(Date startDate, Date endDate, String productionLineId, String finishedProductMaterialCode, String shipmentItemNo) {
        LambdaQueryWrapper<ShutdownCleanMaterialDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShutdownCleanMaterialDO::getProductionLineId, productionLineId);
        if (!StringUtil.isNullOrEmpty(finishedProductMaterialCode)) {
            queryWrapper.eq(ShutdownCleanMaterialDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        }
        queryWrapper.eq(ShutdownCleanMaterialDO::getShipmentItemNo, shipmentItemNo);
        queryWrapper.orderByDesc(ShutdownCleanMaterialDO::getCreateTime);
        queryWrapper.between(ShutdownCleanMaterialDO::getCreateTime, startDate, endDate);
        return shutdownCleanMaterialConverter.dosToEntities(super.list(queryWrapper));
    }
}
