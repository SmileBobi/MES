package cn.com.pinai.user.repository;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.bean.entity.UserQueryEntity;

import java.util.List;

public interface UserRepository {

    UserEntity getUserInfoByUserId(String userId);

    PageResult<UserEntity> userPageQuery(UserQueryEntity userQueryEntity);

    UserEntity loadUserByPhone(String phone);

    List<UserEntity> list(UserQueryEntity userQueryEntity);

    boolean insertUser(UserEntity userEntity);

    boolean editPassword(UserEntity userEntity);

    boolean editStatus(String userId, Integer status);

    boolean resetPassword(String userId, String encryptPassword);

    boolean edit(UserEntity entity);

    boolean delete(String userId);

    Boolean review(String userId);

    Boolean againstReview(String userId);

    UserEntity getEntityByPhone(String phone);

    List<UserEntity> getUserListByNickname(String nickname);

    List<UserEntity> getUserListByIds(List<String> userIds);

    List<UserEntity> getUserInfos(String nickname);

    UserEntity getUserByPhone(String phone);

    UserEntity getByUserId(String userId);

    List<UserEntity> listAvailable();

    UserEntity loadUserByEmail(String email);

    boolean updateLoginAttempts(UserEntity user);

    boolean unLocked(String userId);
}
