package cn.com.pinai.user.service;

import cn.com.pinai.user.bean.api.req.PermissionAddReq;
import cn.com.pinai.user.bean.api.req.PermissionEditReq;
import cn.com.pinai.user.bean.api.resp.PermissionTreeOutInfo;

import java.util.List;

public interface PermissionServiceI {
    void add(PermissionAddReq req);

    void edit(PermissionEditReq req);

    void delete(String permissionId);

    List<PermissionTreeOutInfo> tree();

    List<String> getRoleBindPermission(String roleId);

}
