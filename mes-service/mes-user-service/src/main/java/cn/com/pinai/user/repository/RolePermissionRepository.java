package cn.com.pinai.user.repository;

import java.util.List;

public interface RolePermissionRepository {

    boolean deleteRoleBindPermission(String roleId);

    boolean addRoleBindPermission(String userId, List<String> roles);
}
