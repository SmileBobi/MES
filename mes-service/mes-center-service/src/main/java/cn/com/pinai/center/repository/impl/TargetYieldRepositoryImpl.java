package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FactoryDo;
import cn.com.pinai.center.bean.dataobject.ModelsAttendanceDO;
import cn.com.pinai.center.bean.dataobject.TargetYieldDO;
import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldQueryEntity;
import cn.com.pinai.center.converter.TargetYieldConverter;
import cn.com.pinai.center.mapper.TargetYieldMapper;
import cn.com.pinai.center.repository.TargetYieldRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 目标产量表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-03-10 10:08:01
 */
@Repository
public class TargetYieldRepositoryImpl extends ServiceImpl<TargetYieldMapper, TargetYieldDO> implements
        TargetYieldRepository {

    @Resource
    private TargetYieldConverter targetYieldConverter;

    @Override
    public boolean add(TargetYieldEntity targetYieldEntity) {
        TargetYieldDO targetYieldDO = targetYieldConverter.entityToDo
                (targetYieldEntity);
        return super.save(targetYieldDO);
    }

    @Override
    public boolean edit(TargetYieldEntity targetYieldEntity) {
        targetYieldEntity.setUpdateUser(TokenHelper.getUsername());
        TargetYieldDO targetYieldDO = targetYieldConverter.entityToDo
                (targetYieldEntity);
        return super.updateById(targetYieldDO);
    }

    @Override
    public PageResult<TargetYieldEntity> pageQuery(TargetYieldQueryEntity targetYieldQueryEntity,
                                                   PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TargetYieldDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(targetYieldQueryEntity);
        queryWrapper.orderByDesc(TargetYieldDO::getCreateTime);
        Page<TargetYieldDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return targetYieldConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<TargetYieldEntity> list(TargetYieldQueryEntity targetYieldQueryEntity) {
        LambdaQueryWrapper<TargetYieldDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(targetYieldQueryEntity);
        return targetYieldConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public TargetYieldEntity getByEntity(TargetYieldEntity targetYieldEntity) {
        LambdaQueryWrapper<TargetYieldDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TargetYieldDO::getAttendanceDate, targetYieldEntity.getAttendanceDate());
        queryWrapper.eq(TargetYieldDO::getMachineTypeId, targetYieldEntity.getMachineTypeId());
        queryWrapper.eq(TargetYieldDO::getShift, targetYieldEntity.getShift());
        return targetYieldConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public TargetYieldEntity getOne(String yieldId) {
        LambdaQueryWrapper<TargetYieldDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TargetYieldDO::getYieldId, yieldId);
        return targetYieldConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String yieldId) {
        LambdaQueryWrapper<TargetYieldDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TargetYieldDO::getYieldId, yieldId);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean audit(String yieldId) {
        LambdaUpdateWrapper<TargetYieldDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TargetYieldDO::getYieldId, yieldId);
        updateWrapper.eq(TargetYieldDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        updateWrapper.set(TargetYieldDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return super.update(new TargetYieldDO(), updateWrapper);
    }

    @Override
    public boolean cancelAudit(String yieldId) {
        LambdaUpdateWrapper<TargetYieldDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TargetYieldDO::getYieldId, yieldId);
        updateWrapper.eq(TargetYieldDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(TargetYieldDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        return super.update(new TargetYieldDO(), updateWrapper);
    }

    @Override
    public TargetYieldEntity detail(TargetYieldQueryEntity targetYieldQueryEntity) {
        LambdaQueryWrapper<TargetYieldDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(targetYieldQueryEntity);
        return targetYieldConverter.doToEntity(super.getOne(queryWrapper));
    }
}