package cn.com.pinai.user.repository.impl;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.com.pinai.user.bean.dataobject.RoleDO;
import cn.com.pinai.user.bean.dataobject.UserDO;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;
import cn.com.pinai.user.converter.RoleConverter;
import cn.com.pinai.user.mapper.RoleMapper;
import cn.com.pinai.user.repository.RoleRepository;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Repository
public class RoleRepositoryImpl extends ServiceImpl<RoleMapper, RoleDO> implements RoleRepository {

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private RoleConverter roleConverter;

    @Override
    public boolean add(RoleEntity roleEntity) {
        return super.save(roleConverter.entityToDo(roleEntity));
    }

    @Override
    public boolean edit(RoleEntity entity) {
        RoleDO roleDO = roleConverter.entityToDo(entity);
        LambdaUpdateWrapper<RoleDO> updateWrapper = Wrappers.lambdaUpdate(RoleDO.class);
        updateWrapper.eq(RoleDO::getRoleId, roleDO.getRoleId());
        updateWrapper.set(RoleDO::getName, roleDO.getName());
        updateWrapper.set(RoleDO::getDescription, roleDO.getDescription());
        return super.update(updateWrapper);
    }

    @Override
    public boolean delete(String roleId) {
        LambdaQueryWrapper<RoleDO> deleteWrapper = Wrappers.lambdaQuery(RoleDO.class);
        deleteWrapper.eq(RoleDO::getRoleId, roleId);
        return super.remove(deleteWrapper);
    }

    @Override
    public List<RoleEntity> getRoleListByUserId(String userId) {
        List<RoleDO> roles = roleMapper.getRoleListByUserId(userId);
        if (CollUtil.isNotEmpty(roles)) {
            return roleConverter.dosToEntities(roles);
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public PageResult<RoleEntity> pageQuery(RoleQueryEntity entity) {
        LambdaQueryWrapper<RoleDO> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByDesc(RoleDO::getCreateTime);
        Page page=new Page(entity.getPageIndex(),entity.getPageSize());
        return roleConverter.pageDoToPageEntity(super.page(page,wrapper));
    }

    @Override
    public List<RoleEntity> getRoleList() {
        //LambdaQueryWrapper<RoleDO> queryWrapper = Wrappers.lambdaQuery(RoleDO.class);
        return roleConverter.dosToEntities(super.list());
    }
}
