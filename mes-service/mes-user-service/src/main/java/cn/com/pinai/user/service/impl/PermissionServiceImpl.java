package cn.com.pinai.user.service.impl;

import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.user.bean.api.req.PermissionAddReq;
import cn.com.pinai.user.bean.api.req.PermissionEditReq;
import cn.com.pinai.user.bean.api.resp.PermissionTreeOutInfo;
import cn.com.pinai.user.bean.entity.PermissionEntity;
import cn.com.pinai.user.constant.UserConstant;
import cn.com.pinai.user.converter.PermissionConverter;
import cn.com.pinai.user.repository.PermissionRepository;
import cn.com.pinai.user.service.PermissionServiceI;
import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl implements PermissionServiceI {

    @Resource
    private PermissionConverter permissionConverter;

    @Autowired
    private IdGenerator idGenerator;

    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public void add(PermissionAddReq req) {
        PermissionEntity permissionEntity = permissionConverter.addReqToEntity(req);
        permissionEntity.setPermissionId(idGenerator.generatePermissionId());
        permissionEntity.setIdentification(StrUtil.upperFirst(permissionEntity.getIdentification()));
        permissionRepository.add(permissionEntity);
    }

    @Override
    public void edit(PermissionEditReq req) {
        permissionRepository.edit(permissionConverter.editReqToEntity(req));
    }

    @Override
    public void delete(String permissionId) {
        permissionRepository.delete(permissionId);
    }

    @Override
    public List<String> getRoleBindPermission(String roleId) {
        List<PermissionEntity> entityList = permissionRepository.getPermissionListByRoleId(roleId);
        return entityList.stream().map(PermissionEntity::getPermissionId).collect(Collectors.toList());
    }

    @Override
    public List<PermissionTreeOutInfo> tree() {
        List<PermissionEntity> list = permissionRepository.getPermissionList();
        List<PermissionTreeOutInfo> allList = permissionConverter.entityToTreeOutInfo(list);
        return allList.stream()
                .filter(entity -> entity.getParentId().equals(UserConstant.PermissionConstant.TOP_IDENTIFICATION))
                .map(child -> conversionNode(child, allList))
                .collect(Collectors.toList());
    }

    private PermissionTreeOutInfo conversionNode(PermissionTreeOutInfo child, List<PermissionTreeOutInfo> allList) {
        List<PermissionTreeOutInfo> node = allList.stream()
                .filter(children -> children.getParentId().equals(child.getPermissionId()))
                .map(children -> conversionNode(children, allList))
                .collect(Collectors.toList());
        child.setChildren(node);
        return child;
    }
}
