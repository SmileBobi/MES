package cn.com.pinai.user.feign;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.req.UserQueryReq;
import cn.com.pinai.user.api.resp.UserDetailOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.fallback.UserFallbackFactory;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@FeignClient(value = FeignNameConstants.USER, contextId = "UserFeign", fallbackFactory = UserFallbackFactory.class)
public interface UserFeign {

    @PostMapping(value = "getCurrentUser")
    @ApiOperation(value = "获取当前用户信息")
    public Response<UserDetailOutInfo> getCurrentUserInfo();

    Response<List<UserOutInfo>> getUserList(UserQueryReq userQueryReq);


    @PostMapping(value = "getUserListByNickname")
    @ApiOperation(value = "获取用户列表")
    Response<List<UserOutInfo>> getUserListByNickname(String username);

}
