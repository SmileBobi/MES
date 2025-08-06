package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CustomSwitchDO;
import cn.com.pinai.center.bean.entity.CustomSwitchEntity;
import cn.com.pinai.center.converter.CustomSwitchConverter;
import cn.com.pinai.center.mapper.CustomSwitchMapper;
import cn.com.pinai.center.repository.CustomSwitchRepository;
import cn.com.pinai.core.helper.TokenHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author ljz
 */
@Repository
public class CustomSwitchRepositoryImpl extends ServiceImpl<CustomSwitchMapper, CustomSwitchDO> implements CustomSwitchRepository {

    @Resource
    private CustomSwitchConverter customSwitchConverter;

    @Resource
    private CustomSwitchMapper mapper;

    @Override
    public boolean add(CustomSwitchEntity customSwitchEntity) {
        CustomSwitchDO statusDO = customSwitchConverter.entityToDo(customSwitchEntity);
        return super.save(statusDO);
    }

    @Override
    public boolean edit(CustomSwitchEntity customSwitchEntity) {
        LambdaUpdateWrapper<CustomSwitchDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomSwitchDO::getCategory, customSwitchEntity.getCategory());
        updateWrapper.set(CustomSwitchDO::getStatus, customSwitchEntity.getStatus());
        updateWrapper.set(CustomSwitchDO::getUpdateTime, new Date());
        updateWrapper.set(CustomSwitchDO::getUpdateTime, new Date());
        updateWrapper.set(CustomSwitchDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new CustomSwitchDO(), updateWrapper);
    }

    @Override
    public boolean edit(String category, String status) {
        LambdaUpdateWrapper<CustomSwitchDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomSwitchDO::getCategory, category);
        updateWrapper.set(CustomSwitchDO::getStatus, status);
        updateWrapper.set(CustomSwitchDO::getUpdateTime, new Date());
        updateWrapper.set(CustomSwitchDO::getUpdateTime, new Date());
        updateWrapper.set(CustomSwitchDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new CustomSwitchDO(), updateWrapper);
    }

    @Override
    public CustomSwitchEntity getOneByCategory(String category) {
        LambdaQueryWrapper<CustomSwitchDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomSwitchDO::getCategory, category);
        return customSwitchConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<CustomSwitchEntity> listAll() {
        LambdaQueryWrapper<CustomSwitchDO> queryWrapper = Wrappers.lambdaQuery();
        return customSwitchConverter.dosToEntities(super.list(queryWrapper));
    }
}
