package cn.com.pinai.user.service.impl;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.user.api.resp.RoleOutInfo;
import cn.com.pinai.user.bean.api.req.RoleAddReq;
import cn.com.pinai.user.bean.api.req.RoleEditReq;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;
import cn.com.pinai.user.converter.RoleConverter;
import cn.com.pinai.user.repository.RolePermissionRepository;
import cn.com.pinai.user.repository.RoleRepository;
import cn.com.pinai.user.service.RoleServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleServiceI {

    @Resource
    private RoleConverter roleConverter;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RolePermissionRepository rolePermissionRepository;

    @Autowired
    private IdGenerator idGenerator;

    @Override
    public void add(RoleAddReq req) {
        RoleEntity roleEntity = roleConverter.addReqToEntity(req);
        roleEntity.setRoleId(idGenerator.generateRoleId());
        roleRepository.add(roleEntity);
    }

    @Override
    public void edit(RoleEditReq req) {
        roleRepository.edit(roleConverter.editReqToEntity(req));
    }

    @Override
    public void delete(String roleId) {
        roleRepository.delete(roleId);
    }

    @Override
    public List<RoleOutInfo> getRoleList() {
        return roleConverter.entitiesToOutList(roleRepository.getRoleList());
    }

    @Override
    public PageResult<RoleEntity> pageQuery(RoleQueryEntity entity) {
        return roleRepository.pageQuery(entity);
    }

    @Override
    public List<String> getUserBindRole(String userId) {
        List<RoleEntity> list = roleRepository.getRoleListByUserId(userId);
        return list.stream().map(RoleEntity::getRoleId).collect(Collectors.toList());
    }

    @Override
    public boolean authorizationPermission(String roleId, List<String> permissionIds) {
        List<String> permissionIdDistinct = permissionIds.stream().distinct().collect(Collectors.toList());
        rolePermissionRepository.deleteRoleBindPermission(roleId);
        rolePermissionRepository.addRoleBindPermission(roleId, permissionIdDistinct);
        return Boolean.TRUE;
    }
}
