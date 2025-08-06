package cn.com.pinai.user.repository.impl;

import cn.com.pinai.user.bean.dataobject.RolePermissionDO;
import cn.com.pinai.user.mapper.RolePermissionDOMapper;
import cn.com.pinai.user.repository.RolePermissionRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RolePermissionRepositoryImpl extends ServiceImpl<RolePermissionDOMapper, RolePermissionDO> implements RolePermissionRepository {

    @Override
    public boolean deleteRoleBindPermission(String roleId) {
        LambdaQueryWrapper<RolePermissionDO> queryWrapper = Wrappers.lambdaQuery(RolePermissionDO.class);
        queryWrapper.eq(RolePermissionDO::getRoleId, roleId);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean addRoleBindPermission(String role, List<String> permissions) {
        for (String permission : permissions) {
            RolePermissionDO entity = new RolePermissionDO();
            entity.setPermissionId(permission);
            entity.setRoleId(role);
            super.save(entity);
        }
        return Boolean.TRUE;
    }
}
