package cn.com.pinai.user.repository.impl;

import cn.com.pinai.user.bean.dataobject.PermissionDO;
import cn.com.pinai.user.bean.entity.PermissionEntity;
import cn.com.pinai.user.converter.PermissionConverter;
import cn.com.pinai.user.mapper.PermissionMapper;
import cn.com.pinai.user.repository.PermissionRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * 许可库impl
 *
 * @author pinai
 * @date 2021/12/24
 */
@Repository
@Slf4j
public class PermissionRepositoryImpl extends ServiceImpl<PermissionMapper, PermissionDO> implements PermissionRepository {

    @Resource
    private PermissionMapper permissionMapper;

    @Resource
    private PermissionConverter permissionConverter;

    @Override
    public boolean edit(PermissionEntity entity) {
        PermissionDO permissionDO = permissionConverter.entityToDo(entity);
        LambdaUpdateWrapper<PermissionDO> updateWrapper = Wrappers.lambdaUpdate(PermissionDO.class);
        updateWrapper.eq(PermissionDO::getPermissionId, permissionDO.getPermissionId());
        updateWrapper.set(PermissionDO::getName, permissionDO.getName());
        return super.update(updateWrapper);
    }

    @Override
    public boolean add(PermissionEntity entity) {
        return super.save(permissionConverter.entityToDo(entity));
    }

    @Override
    public boolean delete(String permissionId) {
        LambdaQueryWrapper<PermissionDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(PermissionDO::getPermissionId, permissionId);
        return super.remove(wrapper);
    }

    @Override
    public List<PermissionEntity> getPermissionListByRoleId(String roleId) {
        return permissionConverter.dosToEntities(permissionMapper.rolePermission(roleId));
    }

    @Override
    public List<PermissionEntity> getPermissionList() {
        LambdaQueryWrapper<PermissionDO> wrapper = Wrappers.lambdaQuery();
        return permissionConverter.dosToEntities(super.list(wrapper));
    }
}
