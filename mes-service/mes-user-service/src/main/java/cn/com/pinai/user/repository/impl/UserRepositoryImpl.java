package cn.com.pinai.user.repository.impl;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.com.pinai.user.bean.dataobject.UserDO;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.bean.entity.UserQueryEntity;
import cn.com.pinai.user.converter.UserConverter;
import cn.com.pinai.user.mapper.UserMapper;
import cn.com.pinai.user.repository.UserRepository;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class UserRepositoryImpl extends ServiceImpl<UserMapper, UserDO> implements UserRepository {

    @Resource
    private UserConverter userConverter;

    @Resource
    private UserMapper userMapper;

    @Override
    public UserEntity getUserInfoByUserId(String userId) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class);
        queryWrapper.eq(UserDO::getUserId, userId);
        return userConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean insertUser(UserEntity userEntity) {
        UserDO userDO = userConverter.entityToDo(userEntity);
        return super.save(userDO);
    }

    @Override
    public boolean edit(UserEntity entity) {
        UserDO userDO = userConverter.entityToDo(entity);
        LambdaUpdateWrapper<UserDO> updateWrapper = Wrappers.lambdaUpdate(UserDO.class);
        updateWrapper.eq(UserDO::getUserId, userDO.getUserId());
        updateWrapper.set(StrUtil.isNotBlank(entity.getNickname()), UserDO::getNickname, userDO.getNickname());
        updateWrapper.set(StrUtil.isNotBlank(entity.getPhone()), UserDO::getPhone, userDO.getPhone());
        updateWrapper.set(StrUtil.isNotBlank(entity.getEmail()), UserDO::getEmail, userDO.getEmail());
        return super.update(userDO, updateWrapper);
    }

    @Override
    public boolean delete(String userId) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class);
        queryWrapper.eq(UserDO::getUserId, userId);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean editPassword(UserEntity userEntity) {
        UserDO userDO = userConverter.entityToDo(userEntity);
        LambdaUpdateWrapper<UserDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(UserDO::getUserId, userDO.getUserId());
        updateWrapper.set(UserDO::getPassword, userDO.getPassword());
        updateWrapper.set(UserDO::getUpdateTime, DateUtil.date());
        updateWrapper.set(UserDO::getUpdateUser, TokenHelper.getUsername());
        return super.update(updateWrapper);
    }

    @Override
    public boolean editStatus(String userId, Integer status) {
        LambdaUpdateWrapper<UserDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(UserDO::getStatus, status);
        return this.commonEdit(updateWrapper, userId);
    }

    @Override
    public boolean resetPassword(String userId, String encryptPassword) {
        LambdaUpdateWrapper<UserDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(UserDO::getPassword, encryptPassword);
        return this.commonEdit(updateWrapper, userId);
    }

    @Override
    public UserEntity loadUserByPhone(String phone) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(UserDO::getPhone, phone);
        return userConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public PageResult<UserEntity> userPageQuery(UserQueryEntity userQueryEntity) {
        LambdaQueryWrapper<UserDO> wrapper = MybatisQueryHelper.buildQueryWrapper(userQueryEntity);
        wrapper.orderByDesc(UserDO::getCreateTime);
        Page<UserDO> page = new Page<>(userQueryEntity.getPageIndex(), userQueryEntity.getPageSize());
        Page<UserDO> pageResult = userMapper.selectPage(page, wrapper);
        return userConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<UserEntity> list(UserQueryEntity userQueryEntity) {
        LambdaQueryWrapper<UserDO> wrapper = MybatisQueryHelper.buildQueryWrapper(userQueryEntity);
        List<UserDO> list = super.list(wrapper);
        return userConverter.dosToEntities(list);
    }

    @Override
    public Boolean review(String userId) {
        return editStatus(userId, ReviewStatusEnum.SUCCEED.getStatus());
    }

    @Override
    public Boolean againstReview(String userId) {
        return editStatus(userId, ReviewStatusEnum.FAIL.getStatus());
    }

    @Override
    public UserEntity getEntityByPhone(String phone) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(UserDO::getPhone, phone);
        return userConverter.doToEntity(super.getOne(queryWrapper));
    }

    private boolean commonEdit(LambdaUpdateWrapper<UserDO> updateWrapper, String userId) {
        updateWrapper.eq(UserDO::getUserId, userId);
        return super.update(new UserDO(), updateWrapper);
    }

    @Override
    public List<UserEntity> getUserListByNickname(String nickname) {
        return userMapper.getUserListByNickname(nickname);
    }

    @Override
    public List<UserEntity> getUserListByIds(List<String> userIds) {
        return userMapper.getUserListByIds(userIds);
    }

    @Override
    public List<UserEntity> getUserInfos(String nickname) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class);
        if (!StringUtils.isNullOrEmpty(nickname)) {
            queryWrapper.like(UserDO::getNickname, nickname);
        }
        return userConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public UserEntity getUserByPhone(String phone) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class);
        if (!StringUtils.isNullOrEmpty(phone)) {
            queryWrapper.like(UserDO::getPhone, phone);
        }
        return userConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public UserEntity getByUserId(String userId) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class);
        if (!StringUtils.isNullOrEmpty(userId)) {
            queryWrapper.like(UserDO::getUserId, userId);
        }
        return userConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<UserEntity> listAvailable() {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class);
        queryWrapper.eq(UserDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return userConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public UserEntity loadUserByEmail(String email) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(UserDO::getEmail, email);
        return userConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateLoginAttempts(UserEntity entity) {
        return userMapper.updateLoginAttempts(entity.getUserId(), entity.getLoginAttempts(), entity.getLocked());
    }

    @Override
    public boolean unLocked(String userId) {
        LambdaUpdateWrapper<UserDO> updateWrapper = Wrappers.lambdaUpdate(UserDO.class);
        updateWrapper.eq(UserDO::getUserId, userId);
        updateWrapper.set(UserDO::getLocked, 0);
        updateWrapper.set(UserDO::getLoginAttempts, 0);
        return super.update(updateWrapper);
    }
}
