package cn.com.pinai.user.service;

import cn.com.pinai.user.bean.api.req.AuthEmailUserReq;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.entity.UserEntity;

public interface UserAuthServiceI {

    UserEntity login(AuthUserReq loginUserReq);

    boolean equipmentLogin(String loginReq);

    UserEntity emailLogin(AuthEmailUserReq loginUserReq);
}
