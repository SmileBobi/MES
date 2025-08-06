package cn.com.pinai.user.service.impl;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.cache.CacheManager;
import cn.com.pinai.center.bean.api.resp.EquipmentOperationOutput;
import cn.com.pinai.core.bean.entity.EquipmentBindEntity;
import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.exception.AuthenticationCodeFailureException;
import cn.com.pinai.core.exception.AuthenticationFailureException;
import cn.com.pinai.core.exception.PasswordFailureException;
import cn.com.pinai.core.exception.UserStateErrorException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.PasswordHelper;
import cn.com.pinai.user.api.resp.EquipmentOutInfo;
import cn.com.pinai.user.bean.api.req.AuthEmailUserReq;
import cn.com.pinai.user.bean.api.req.AuthEquimpentReq;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.entity.*;
import cn.com.pinai.user.constant.UserResponseCode;
import cn.com.pinai.user.converter.LoginConverter;
import cn.com.pinai.user.converter.UserConverter;
import cn.com.pinai.user.enums.LoginTypeEnum;
import cn.com.pinai.user.enums.RoleTypeEnum;
import cn.com.pinai.user.feign.EquipmentFeign;
import cn.com.pinai.user.repository.PermissionRepository;
import cn.com.pinai.user.repository.RoleRepository;
import cn.com.pinai.user.repository.UserRepository;
import cn.com.pinai.user.service.UserAuthServiceI;
import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserAuthServiceImpl implements UserAuthServiceI {

    @Resource
    private UserRepository userRepository;

    @Resource
    private RoleRepository roleRepository;

    @Resource
    private PermissionRepository permissionRepository;

    @Resource
    private UserConverter userConverter;

    @Resource
    private EquipmentFeign equipmentFeign;

    @Resource
    private CacheManager cacheManager;

    @Override
    public UserEntity emailLogin(AuthEmailUserReq loginUserReq) {
        EmailLoginEntity loginEntity = LoginConverter.INSTANCE.reqToEmailEntity(loginUserReq);
        String password = loginEntity.getPassword();
        String email = loginEntity.getEmail();
        String code = loginEntity.getCode();
        UserEntity user = userRepository.loadUserByEmail(email);
        // 用户不存在
        Assert.notNull(user, AuthenticationFailureException::new);
        // 校验用户是否被锁定
        Assert.isFalse(user.getLocked() == 1, UserResponseCode.USER_IS_LOCKED);
        // 校验密码
        String encryptPassword = PasswordHelper.encryptPassword(password);
        if (!user.getPassword().equals(encryptPassword)) {
            // 增加错误计数
            user.setLoginAttempts(user.getLoginAttempts() + 1);

            // 检查是否达到锁定阈值
            if (user.getLoginAttempts() >= 3) {
                user.setLocked(1);
            }
            userRepository.updateLoginAttempts(user);
            Assert.isFalse(user.getLoginAttempts() >= 3, UserResponseCode.LOGIN_CODE_ERROR);
        }
        Assert.equals(encryptPassword, user.getPassword(), PasswordFailureException::new);
        // 校验验证码
        String storedCode = (String) cacheManager.get(email);
        Assert.equals(code, storedCode, AuthenticationCodeFailureException::new);
        // 校验账号状态
        Integer status = user.getStatus();
        Assert.equals(status, ReviewStatusEnum.SUCCEED.getStatus(), UserStateErrorException::new);
        List<RoleEntity> roles = roleRepository.getRoleListByUserId(user.getUserId());
        Assert.isFalse(CollUtil.isEmpty(roles), UserResponseCode.USER_ROLE_IS_NULL);
        //获取权限
        List<String> rolePermission = getRolePermission(roles.stream().map(RoleEntity::getRoleId).collect(Collectors.toList()));
        Assert.isFalse(CollUtil.isEmpty(rolePermission), UserResponseCode.USER_PERMISSION_IS_NULL);
        //绑定设备
        EquipmentOperationOutput operationOutput = this.userBindEquipment(loginEntity.getType(), loginEntity.getEquipmentId(), user);
        // 登录成功：重置计数器
        user.setLoginAttempts(0);
        user.setLocked(0);
        userRepository.updateLoginAttempts(user);
        // 删除验证码
        cacheManager.del(email);
        // 登录
        StpUtil.login(user.getUserId());
        this.userDetailOutInfoCache(user, roles, rolePermission, operationOutput);
        return user;
    }

    @Override
    public UserEntity login(AuthUserReq loginUserReq) {
        LoginEntity loginEntity = LoginConverter.INSTANCE.reqToEntity(loginUserReq);
        String password = loginEntity.getPassword();
        String identification = loginEntity.getIdentification();
        UserEntity user = userRepository.loadUserByPhone(identification);
        // 用户不存在
        Assert.notNull(user, AuthenticationFailureException::new);
        // 校验密码
        String encryptPassword = PasswordHelper.encryptPassword(password);
        Assert.equals(encryptPassword, user.getPassword(), AuthenticationFailureException::new);
        // 校验账号状态
        Integer status = user.getStatus();
        Assert.equals(status, ReviewStatusEnum.SUCCEED.getStatus(), UserStateErrorException::new);
        List<RoleEntity> roles = roleRepository.getRoleListByUserId(user.getUserId());
        Assert.isFalse(CollUtil.isEmpty(roles), UserResponseCode.USER_ROLE_IS_NULL);
        //获取权限
        List<String> rolePermission = getRolePermission(roles.stream().map(RoleEntity::getRoleId).collect(Collectors.toList()));
        Assert.isFalse(CollUtil.isEmpty(rolePermission), UserResponseCode.USER_PERMISSION_IS_NULL);
        //绑定设备
        EquipmentOperationOutput operationOutput = this.userBindEquipment(loginEntity.getType(), loginEntity.getEquipmentId(), user);
        // 登录
        StpUtil.login(user.getUserId());
        this.userDetailOutInfoCache(user, roles, rolePermission, operationOutput);
        return user;
    }

    @Override
    public boolean equipmentLogin(String loginReq) {
        if (StrUtil.isBlank(loginReq)) {
            return false;
        }
        try {
            AuthEquimpentReq bean = JSONUtil.toBean(loginReq, AuthEquimpentReq.class);
            if (StrUtil.isBlank(bean.getEquipmentId()) || StrUtil.isBlank(bean.getIdentification()) || StrUtil.isBlank(bean.getPassword())) {
                return false;
            }
            UserEntity user = userRepository.loadUserByPhone(bean.getIdentification());
            // 用户不存在
            Assert.notNull(user, AuthenticationFailureException::new);
            // 校验密码
            String encryptPassword = PasswordHelper.encryptPassword(bean.getPassword());
            Assert.equals(encryptPassword, user.getPassword(), AuthenticationFailureException::new);
            Response<EquipmentOutInfo> equipment = equipmentFeign.getOutInfoByEquipmentId(bean.getEquipmentId());
            EquipmentOutInfo equipmentOutInfo = equipment.getData();
            Assert.notNull(equipmentOutInfo, UserResponseCode.LOGIN_EQUIPMENT_ERROR, bean.getEquipmentId());
            return true;
        } catch (Exception e) {
            log.error("equipment login error", e.getMessage());
            return false;
        }
    }

    private EquipmentOperationOutput userBindEquipment(String loginType, String equipmentId, UserEntity user) {
        EquipmentOperationOutput output;
        if (loginType.equals(LoginTypeEnum.PRODUCT_LINE.getType())) {
            Response<EquipmentOutInfo> equipment = equipmentFeign.getOutInfoByEquipmentId(equipmentId);
            EquipmentOutInfo equipmentOutInfo = equipment.getData();
            Assert.notNull(equipmentOutInfo, UserResponseCode.LOGIN_EQUIPMENT_ERROR, equipmentId);
            output = new EquipmentOperationOutput();
            output.setProductionLineId(equipmentOutInfo.getProductionLineId());
            output.setProductionLineName(equipmentOutInfo.getProductionLineName());
            output.setEquipmentId(equipmentOutInfo.getEquipmentId());
            output.setEquipmentName(equipmentOutInfo.getName());
            return output;
            //return redisLockUtil.executeWithLock(equipmentId, () -> {
            //    EquipmentOperationOutput output;
            //    //获取用户当前已绑定的设备:如果该用户已经绑定设备、判断设备编号是否一致、如果设备一致、则直接返回原绑定设备信息，如果不一致提示让用户重新退出登录
            //    Response<EquipmentOperationOutput> operation = equipmentOperationFeign.getEquipmentOperationByUserId(user.getUserId());
            //    EquipmentOperationOutput data = operation.getData();
            //    if (ObjectUtil.isNotNull(data)) {
            //        // Assert.isTrue(data.getEquipmentId().equals(equipmentId), UserResponseCode.LOGIN_UNBIND_EQUIPMENT, equipmentId);
            //        output = data;
            //    } else {
            //        EquipmentOperationAddReq addReq = EquipmentOperationAddReq.builder().equipmentId(equipmentId).createUserId(user.getUserId()).createUser(user.getNickname()).build();
            //        Response<EquipmentOperationOutput> outputResponse = equipmentOperationFeign.create(addReq);
            //        Assert.isTrue(outputResponse.isSuccess(), UserResponseCode.LOGIN_BIND_EQUIPMENT_ERROR, outputResponse.getMessage());
            //        output = outputResponse.getData();
            //    }
            //    output.setProductionLineId(equipmentOutInfo.getProductionLineId());
            //    output.setProductionLineName(equipmentOutInfo.getProductionLineName());
            //    output.setEquipmentName(equipmentOutInfo.getName());
            //    return output;
            //});
        }
        return null;
    }

    private void userDetailOutInfoCache(UserEntity user, List<RoleEntity> roles, List<String> permissions, EquipmentOperationOutput operationOutput) {
        SaSession session = StpUtil.getSession();
        //只要角色集合出现非需要机台的角色、设备信息就不是必填
        long count = roles.stream().filter(item -> item.getType().equals(RoleTypeEnum.COMMON.getType())).count();
        if (count == 0) {
            Assert.notNull(operationOutput, UserResponseCode.LOGIN_PRODUCTION_ERROR);
        }
        UserSessionEntity userSession = userConverter.userEntityToSessionEntity(user);
        if (ObjectUtil.isNotNull(operationOutput)) {
            EquipmentBindEntity equipmentBindEntity = new EquipmentBindEntity();
            equipmentBindEntity.setEquipmentId(operationOutput.getEquipmentId());
            equipmentBindEntity.setEquipmentName(operationOutput.getEquipmentName());
            equipmentBindEntity.setProductionLineId(operationOutput.getProductionLineId());
            equipmentBindEntity.setProductionLineName(operationOutput.getProductionLineName());
            equipmentBindEntity.setOperationId(operationOutput.getOperationId());
            userSession.setEquipmentBindInfo(equipmentBindEntity);
        }
        userSession.setRoles(roles.stream().map(RoleEntity::getName).collect(Collectors.toList()));
        userSession.setPermissions(permissions);
        session.set(CacheKeyPrefixEnum.USER_INFO.getPrefix(), userSession);
        session.set(GlobalConstant.AuthenticationConstant.USER_NAME_HEADER, userSession.getUsername());
    }

    private List<String> getRolePermission(List<String> roles) {
        if (CollUtil.isEmpty(roles)) {
            return Collections.EMPTY_LIST;
        }
        List<PermissionEntity> list = new ArrayList<>();
        roles.forEach(roleId -> {
            List<PermissionEntity> entities = permissionRepository.getPermissionListByRoleId(roleId);
            if (CollUtil.isNotEmpty(entities)) {
                list.addAll(entities);
            }
        });
        if (CollUtil.isEmpty(list)) {
            return Collections.EMPTY_LIST;
        }
        //去除重复
        ArrayList<PermissionEntity> permissionEntities = new ArrayList<>(new HashSet<>(list));
        return permissionEntities.stream().map(PermissionEntity::getIdentification).collect(Collectors.toList());
    }
}
