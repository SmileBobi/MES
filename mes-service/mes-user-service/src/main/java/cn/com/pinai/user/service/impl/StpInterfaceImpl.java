package cn.com.pinai.user.service.impl;

import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.bean.entity.PermissionEntity;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.constant.UserResponseCode;
import cn.com.pinai.user.repository.PermissionRepository;
import cn.com.pinai.user.repository.RoleRepository;
import cn.dev33.satoken.stp.StpInterface;
import cn.hutool.core.collection.CollUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 鉴权时需要调用的方法
 */
@Component
@Slf4j
public class StpInterfaceImpl implements StpInterface {
    @Resource
    private RoleRepository roleRepository;
    @Resource
    private PermissionRepository permissionRepository;
    /**
     * StpUtil.getPermissionList()时调用
     * StpUtil.checkPermission("DoubleCheck");判断是否具有此权限
     * @param loginId  StpUtil.login()中设置的值
     * @param loginType
     * @return
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        List<RoleEntity> roles = roleRepository.getRoleListByUserId((String) loginId);
        Assert.isFalse(CollUtil.isEmpty(roles), UserResponseCode.USER_ROLE_IS_NULL);
        //获取权限
        return getRolePermission(roles.stream().map(RoleEntity::getRoleId).collect(Collectors.toList()));
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        List<RoleEntity> roles = roleRepository.getRoleListByUserId((String) loginId);
        if(CollectionUtils.isNotEmpty(roles)){
            return roles.stream().map(RoleEntity::getRoleId).collect(Collectors.toList());
        }
       return null;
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
