package cn.com.pinai.user.controller;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.RoleOutInfo;
import cn.com.pinai.user.bean.api.req.*;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;
import cn.com.pinai.user.converter.RoleConverter;
import cn.com.pinai.user.service.RoleServiceI;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/role")
@Api(tags = "角色")
public class RoleController {

    @Resource
    private RoleConverter roleConverter;

    @Autowired
    private RoleServiceI roleServiceI;


    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated RoleAddReq req) {
        roleServiceI.add(req);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated RoleEditReq req) {
        roleServiceI.edit(req);
        return Response.OK_VOID;
    }

    @DeleteMapping(value = "delete/{roleId}")
    @LogAnnotation
    public Response<Boolean> delete(@PathVariable("roleId") String roleId) {
        roleServiceI.delete(roleId);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<RoleOutInfo>> pageQuery(@RequestBody RoleQueryReq queryReq) {
        RoleQueryEntity entity = roleConverter.reqToQueryEntity(queryReq);
        PageResult<RoleEntity> pageResult = roleServiceI.pageQuery(entity);
        return Response.ok(roleConverter.pageEntityToPageOut(pageResult));
    }

    @GetMapping(value = "getRoleList")
    public Response<List<RoleOutInfo>> getRoleList() {
        return Response.ok(roleServiceI.getRoleList());
    }

    @GetMapping(value = "getUserBindRole/{userId}")
    public Response<List<String>> getUserBindRole(@PathVariable(value = "userId") String userId) {
        return Response.ok(roleServiceI.getUserBindRole(userId));
    }

    @PostMapping(value = "authorizationPermission")
    @LogAnnotation
    public Response authorizationPermission(@RequestBody @Validated AuthorizationPermissionReq req) {
        roleServiceI.authorizationPermission(req.getRoleId(), req.getPermissions());
        return Response.OK_VOID;
    }
}
