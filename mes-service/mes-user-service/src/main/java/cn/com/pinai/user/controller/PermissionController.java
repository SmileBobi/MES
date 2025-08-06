package cn.com.pinai.user.controller;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.RoleOutInfo;
import cn.com.pinai.user.bean.api.req.PermissionAddReq;
import cn.com.pinai.user.bean.api.req.PermissionEditReq;
import cn.com.pinai.user.bean.api.req.RoleQueryReq;
import cn.com.pinai.user.bean.api.resp.PermissionTreeOutInfo;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;
import cn.com.pinai.user.service.PermissionServiceI;
import io.swagger.annotations.Api;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.sql.ResultSet;
import java.util.List;

@RestController
@RequestMapping("/permission")
@Api(tags = "权限管理")
public class PermissionController {

    @Resource
    private PermissionServiceI permissionServiceI;

    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated PermissionAddReq req) {
        permissionServiceI.add(req);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated PermissionEditReq req) {
        permissionServiceI.edit(req);
        return Response.OK_VOID;
    }

    @DeleteMapping(value = "delete/{permissionId}")
    @LogAnnotation
    public Response<Boolean> delete(@PathVariable("permissionId") String permissionId) {
        permissionServiceI.delete(permissionId);
        return Response.OK_VOID;
    }

    @GetMapping(value = "tree")
    public Response tree() {
        List<PermissionTreeOutInfo> tree = permissionServiceI.tree();
        return Response.ok(tree);
    }

    @GetMapping(value = "getRoleBindPermission/{roleId}")
    public Response<List<String>> getRoleBindPermission(@PathVariable("roleId") String roleId) {
        return Response.ok(permissionServiceI.getRoleBindPermission(roleId));
    }
}
