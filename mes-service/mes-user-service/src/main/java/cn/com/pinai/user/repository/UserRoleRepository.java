package cn.com.pinai.user.repository;

import java.util.List;

public interface UserRoleRepository {

    boolean deleteUserBindRole(String userId);

    boolean addUserBindRole(String userId, List<String> roles);
}
