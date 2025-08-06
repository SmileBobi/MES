package cn.com.pinai.user.controller;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.cache.CacheManager;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.exception.NotLoginException;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import cn.com.pinai.user.api.req.UserQueryListReq;
import cn.com.pinai.user.api.req.UserQueryReq;
import cn.com.pinai.user.api.resp.UserDetailOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.api.req.*;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.converter.UserConverter;
import cn.com.pinai.user.feign.UserFeign;
import cn.com.pinai.user.service.UserServiceI;
import cn.dev33.satoken.stp.StpUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/user/userManage")
@Slf4j
@Api(tags = "用户管理")
public class UserController implements UserFeign {

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private UserServiceI userService;

    @Resource
    private UserConverter userConverter;

    @Resource
    private BatchHelper batchHelper;


    @PostMapping(value = "add")
    @LogAnnotation
    public Response<UserOutInfo> userAdd(@RequestBody @Validated UserAddReq userAddReq) {
        return Response.ok(userService.addUser(userAddReq));
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    public Response userUpdate(@RequestBody @Validated UserEditReq userEditReq) {
        userService.editUser(userEditReq);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    public Response deleteUser(@RequestParam("userId") String userId) {
        userService.delete(userId);
        return Response.OK_VOID;
    }

    @PostMapping(value = "getUser")
    public Response<String> getUser(@RequestParam(value = "id") Long id) {
        cacheManager.set("hello", "world");
        Object value = cacheManager.get("hello");
        log.info("value is : {}", value);
        return Response.ok("hello");
    }

    @PostMapping(value = "editPassword")
    @LogAnnotation(saveRequest = false)
    public Response editPassword(@RequestBody @Validated UserEditPasswordReq req) {
        userService.editPassword(req.getOldPassword(), req.getNewPassword());
        return Response.OK_VOID;
    }
    @PostMapping(value = "unLocked")
    @LogAnnotation
    public Response unLocked(@RequestParam("userId") String userId) {
        userService.unLocked(userId);
        return Response.OK_VOID;
    }

    @Override
    public Response<UserDetailOutInfo> getCurrentUserInfo() {
        // TODO：之后改成拦截器等方式
        if (!StpUtil.isLogin()) {
            throw new NotLoginException();
        }
        String userId = TokenHelper.getUserId();
        UserSessionEntity userSession = StpUtil.getSession().getModel(CacheKeyPrefixEnum.USER_INFO.getPrefix(), UserSessionEntity.class);
        return Response.ok(userConverter.userSessionToOutInfo(userSession));
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<UserOutInfo>> pageQuery(@RequestBody UserQueryPageReq queryReq) {
        return Response.ok(userService.userQuery(queryReq));
    }

    @Override
    public Response<List<UserOutInfo>> getUserList(UserQueryReq userQueryReq) {
        List<UserEntity> userList = userService.getUserListByIds(userQueryReq.getUserIds());
        return Response.ok(userConverter.entitiesToOutList(userList));
    }

    @Override
    public Response<List<UserOutInfo>> getUserListByNickname(String nickname) {
        List<UserEntity> userList = userService.getUserListByNickname(nickname);
        return Response.ok(userConverter.entitiesToOutList(userList));
    }

    @PostMapping(value = "authorizationRole")
    @LogAnnotation
    public Response authorizationRole(@RequestBody @Validated AuthorizationRoleReq req) {
        userService.authorizationRole(req.getUserId(), req.getRoles());
        return Response.OK_VOID;
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    public Response batchHandle(@RequestBody @Validated UserBatchReq req) {
        BatchEntity batchEntity = userConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.USER.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

    @PostMapping(value = "getUserList")
    @LogAnnotation
    public Response<List<UserOutInfo>> getUserInfos(UserQueryListReq userQueryListReq) {
        List<UserEntity> userList = userService.getUserInfos(userQueryListReq.getNickname());
        return Response.ok(userConverter.entitiesToOutList(userList));
    }

    @ApiOperation(value = "获取已审核的用户")
    @GetMapping(value = "listAvailable")
    @LogAnnotation
    public Response<List<UserOutInfo>> listAvailable() {
        List<UserEntity> userList = userService.listAvailable();
        return Response.ok(userConverter.entitiesToOutList(userList));
    }
}
