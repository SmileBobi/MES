package cn.com.pinai.user.converter;

import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.req.UserQueryReq;
import cn.com.pinai.user.api.resp.UserDetailOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.api.req.UserAddReq;
import cn.com.pinai.user.bean.api.req.UserEditReq;
import cn.com.pinai.user.bean.api.req.UserQueryPageReq;
import cn.com.pinai.user.bean.dataobject.UserDO;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.bean.entity.UserQueryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserConverter extends BatchConverter, EntityDoConverter<UserEntity, UserDO>, EntityOutConverter<UserEntity, UserOutInfo> {

    UserQueryEntity reqToUserQueryDto(UserQueryPageReq req);

    UserQueryEntity userQueryReqToEntity(UserQueryReq userQueryReq);

    UserEntity userAddReqToEntity(UserAddReq req);

    UserEntity userAddReqToEntity(UserEditReq req);

    @Mappings({
            @Mapping(source = "nickname", target = "username")
    })
    UserSessionEntity userEntityToSessionEntity(UserEntity userEntity);

    @Mappings({
            @Mapping(source = "equipmentBindInfo", target = "equipmentOutInfo")
    })
    UserDetailOutInfo userSessionToOutInfo(UserSessionEntity userSession);

}
