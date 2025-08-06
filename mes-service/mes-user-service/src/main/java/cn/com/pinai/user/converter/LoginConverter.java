package cn.com.pinai.user.converter;

import cn.com.pinai.user.bean.api.req.AuthEmailUserReq;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.entity.EmailLoginEntity;
import cn.com.pinai.user.bean.entity.LoginEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface LoginConverter {

    LoginConverter INSTANCE = Mappers.getMapper(LoginConverter.class);

    LoginEntity reqToEntity(AuthUserReq req);

    EmailLoginEntity reqToEmailEntity(AuthEmailUserReq loginUserReq);
}
