package cn.com.pinai.user.service.impl;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.exception.AuthenticationFailureException;
import cn.com.pinai.core.exception.NotLoginException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.core.helper.PasswordHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.lock.RedisLockUtil;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.api.req.UserAddReq;
import cn.com.pinai.user.bean.api.req.UserQueryPageReq;
import cn.com.pinai.user.bean.api.req.UserEditReq;
import cn.com.pinai.user.bean.entity.UserDetailInfoEntity;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.bean.entity.UserQueryEntity;
import cn.com.pinai.user.constant.UserConstant;
import cn.com.pinai.user.constant.UserResponseCode;
import cn.com.pinai.user.converter.UserConverter;
import cn.com.pinai.user.repository.UserRepository;
import cn.com.pinai.user.repository.UserRoleRepository;
import cn.com.pinai.user.service.UserServiceI;
import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 用户服务impl
 *
 * @author pinai
 * @date 2022/01/04
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.USER)
public class UserServiceImpl implements UserServiceI, BatchHandler<UserEntity> {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Resource
    private UserConverter userConverter;

    @Autowired
    private IdGenerator idGenerator;

    @Autowired
    private RedisLockUtil redisLockUtil;

    @Override
    public UserDetailInfoEntity getCurrentUserInfo() {
        return null;
    }

    @Override
    public UserOutInfo addUser(UserAddReq userAddReq) {
        String phone = userAddReq.getPhone();
        return redisLockUtil.executeWithLock(phone, () -> {
            this.checkUserByPhone(userAddReq.getPhone());
            this.checkUserByEmail(userAddReq.getEmail());
            UserEntity userEntity = userConverter.userAddReqToEntity(userAddReq);
            String password = PasswordHelper.encryptPassword(UserConstant.DEFAULT_PASSWORD);
            userEntity.setPassword(password);
            String userId = idGenerator.generateUserId();
            userEntity.setUserId(userId);
            userRepository.insertUser(userEntity);
            return userConverter.entityToOut(userEntity);
        });
    }

    @Override
    public void editUser(UserEditReq userEditReq) {
        UserEntity userEntity = userConverter.userAddReqToEntity(userEditReq);
        String phone = userEditReq.getPhone();
        redisLockUtil.executeWithLock(phone, () -> {
            UserEntity entity = userRepository.getUserInfoByUserId(userEntity.getUserId());
            Assert.notNull(entity, UserResponseCode.USER_NOT_EXISTED, userEntity.getUserId());
            //如果手机号码发生变更情况下重新校验是否重复
            if (!userEntity.getPhone().equals(entity.getPhone())) {
                this.checkUserByPhone(userEntity.getPhone());
            }
            //如果邮箱发生变更情况下重新校验是否重复
            if (!userEntity.getEmail().equals(entity.getEmail())) {
                this.checkUserByPhone(userEntity.getEmail());
            }
            //已审核手机号不能发生变更
            if (entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus())) {
                userEntity.setPhone(StrUtil.EMPTY);
            }
            userRepository.edit(userEntity);
            return Boolean.TRUE;
        });

    }

    @Override
    public void delete(String userId) {
        UserEntity info = userRepository.getUserInfoByUserId(userId);
        Assert.notNull(info, UserResponseCode.USER_NOT_EXISTED, userId);
        String userCode = TokenHelper.getUserId();
        if (StrUtil.isNotBlank(userCode)) {
            Assert.isFalse(TokenHelper.getUserId().equals(userId), UserResponseCode.DELETE_SAME_ID, userId);
        }
        Assert.isFalse(info.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), UserResponseCode.USER_REVIEW_SUCCESS, userId);
        userRepository.delete(userId);
    }

    @Override
    public List<UserEntity> listAvailable() {
        return userRepository.listAvailable();
    }

    @Override
    public void editPassword(String oldPassword, String newPassword) {
        String userId = TokenHelper.getUserId();
        //用户未登录
        Assert.notNull(userId, NotLoginException::new);
        UserEntity userEntity = userRepository.getUserInfoByUserId(userId);
        //查找用户失败
        Assert.notNull(userEntity, AuthenticationFailureException::new);
        String encryptOldPassword = PasswordHelper.encryptPassword(oldPassword);
        //密码和原密码不相同
        Assert.equals(encryptOldPassword, userEntity.getPassword(), UserResponseCode.USER_OLD_PASSWORD_ERROR);
        String encryptNewPassword = PasswordHelper.encryptPassword(newPassword);
        userEntity.setPassword(encryptNewPassword);
        userRepository.editPassword(userEntity);
    }

    @Override
    public PageResult<UserOutInfo> userQuery(UserQueryPageReq userQueryReq) {
        UserQueryEntity userQueryEntity = userConverter.reqToUserQueryDto(userQueryReq);
        PageResult<UserEntity> pageResult = userRepository.userPageQuery(userQueryEntity);
        for (UserEntity user : pageResult.getData()) {
            user.setStatusDesc(ReviewStatusEnum.getDescByStatus(user.getStatus()));
        }
        return userConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public List<UserEntity> getUserList(UserQueryEntity userQueryEntity) {
        return userRepository.list(userQueryEntity);
    }

    @Override
    public boolean authorizationRole(String userId, List<String> roles) {
        UserEntity userEntity = userRepository.getUserInfoByUserId(userId);
        Assert.notNull(userEntity, UserResponseCode.USER_NOT_EXISTED, userId);
        //解除当前用户绑定的角色、绑定新的角色集
        userRoleRepository.deleteUserBindRole(userId);
        userRoleRepository.addUserBindRole(userId, roles);
        return Boolean.TRUE;
    }

    @Override
    public UserEntity checkEntityExist(String identifyingId) {
        UserEntity user = userRepository.getUserInfoByUserId(identifyingId);
        Assert.notNull(user, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        return user;
    }

    @Override
    public void batchResetPasswordHandler(UserEntity entity, String identifyingId) {
        String encryptPassword = PasswordHelper.encryptPassword(UserConstant.DEFAULT_PASSWORD);
        Assert.isTrue(userRepository.resetPassword(identifyingId, encryptPassword), BatchHandleResponseCode.RESET_PASSWORD_ERROR, identifyingId);
    }

    @Override
    public void batchReviewHandler(UserEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(userRepository.review(identifyingId), BatchHandleResponseCode.REVIEW_ERROR, identifyingId);
    }

    @Override
    public void batchAgainstReviewHandler(UserEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(userRepository.againstReview(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_ERROR, identifyingId);
    }

    private void checkUserByPhone(String phone) {
        Assert.isNull(userRepository.getEntityByPhone(phone), UserResponseCode.USER_PHONE_EXISTED, phone);
    }

    private void checkUserByEmail(String email) {
        Assert.isNull(userRepository.loadUserByEmail(email), UserResponseCode.USER_EMAIL_EXISTED, email);
    }

    @Override
    public List<UserEntity> getUserListByNickname(String nickname) {
        return userRepository.getUserListByNickname(nickname);
    }

    @Override
    public List<UserEntity> getUserListByIds(List<String> userIds) {
        return userRepository.getUserListByIds(userIds);
    }

    @Override
    public List<UserEntity> getUserInfos(String nickname) {
        return userRepository.getUserInfos(nickname);
    }

    @Override
    public UserEntity getUserByPhone(String phone) {
        return userRepository.getUserByPhone(phone);
    }

    @Override
    public UserEntity getByUserId(String userId) {
        return userRepository.getByUserId(userId);
    }

    @Override
    public UserEntity loadUserByEmail(String email) {
        return userRepository.loadUserByEmail(email);
    }

    @Override
    public boolean unLocked(String userId) {
        return userRepository.unLocked(userId);
    }
}
