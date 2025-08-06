package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.req.UserQueryReq;
import cn.com.pinai.user.api.resp.UserDetailOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserFallbackFactory implements FallbackFactory<UserFeign> {

    @Override
    public UserFeign create(Throwable cause) {
        return new UserFeign() {
            @Override
            public Response<UserDetailOutInfo> getCurrentUserInfo() {
                return Response.OK_VOID;
            }

            @Override
            public Response<List<UserOutInfo>> getUserList(UserQueryReq userQueryReq) {
                return Response.OK_VOID;
            }

            @Override
            public Response<List<UserOutInfo>> getUserListByNickname(String username) {
                return Response.OK_VOID;
            }
        };
    }
}
