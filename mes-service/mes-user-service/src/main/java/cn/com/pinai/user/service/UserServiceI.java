package cn.com.pinai.user.service;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.api.req.UserAddReq;
import cn.com.pinai.user.bean.api.req.UserEditReq;
import cn.com.pinai.user.bean.api.req.UserQueryPageReq;
import cn.com.pinai.user.bean.entity.UserDetailInfoEntity;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.bean.entity.UserQueryEntity;

import java.util.List;

/**
 * 用户servicei
 *
 * @author pinai
 * @date 2021/12/16
 */
public interface UserServiceI {

    UserDetailInfoEntity getCurrentUserInfo();

    PageResult<UserOutInfo> userQuery(UserQueryPageReq userQueryReq);

    List<UserEntity> getUserList(UserQueryEntity userQueryEntity);

    UserOutInfo addUser(UserAddReq userAddReq);

    void editUser(UserEditReq userEditReq);

    void delete(String userId);

    void editPassword(String oldPassword, String newPassword);

    boolean authorizationRole(String userId, List<String> roles);

    List<UserEntity> getUserListByNickname(String nickname);

    List<UserEntity> getUserListByIds(List<String> userIds);

    List<UserEntity> getUserInfos(String nickname);

    UserEntity getUserByPhone(String phone);

    UserEntity getByUserId(String userId);

    List<UserEntity> listAvailable();

    UserEntity loadUserByEmail(String email);

    boolean unLocked(String userId);
}
