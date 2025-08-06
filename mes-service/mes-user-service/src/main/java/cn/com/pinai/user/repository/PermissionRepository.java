package cn.com.pinai.user.repository;

import cn.com.pinai.user.bean.entity.PermissionEntity;

import java.util.List;

public interface PermissionRepository {

    List<PermissionEntity> getPermissionListByRoleId(String roleId);

    boolean edit(PermissionEntity entity);

    boolean add(PermissionEntity entity);

    boolean delete(String permissionId);

    List<PermissionEntity> getPermissionList();

}
