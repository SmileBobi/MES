package cn.com.pinai.user.service;


import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.RoleOutInfo;
import cn.com.pinai.user.bean.api.req.RoleAddReq;
import cn.com.pinai.user.bean.api.req.RoleEditReq;
import cn.com.pinai.user.bean.api.req.RoleQueryReq;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;

import java.util.List;

public interface RoleServiceI {

    void add(RoleAddReq req);

    void edit(RoleEditReq req);

    void delete(String roleId);

    List<RoleOutInfo> getRoleList();

    boolean authorizationPermission(String roleId, List<String> permissionIds);

    PageResult<RoleEntity> pageQuery(RoleQueryEntity entity);

    List<String> getUserBindRole(String userId);

}
