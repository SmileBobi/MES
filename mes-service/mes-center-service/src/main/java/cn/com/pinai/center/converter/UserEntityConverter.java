package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.entity.UserEntity;
import cn.com.pinai.center.bean.entity.UserQueryEntity;
import cn.com.pinai.user.api.req.UserQueryReq;
import cn.com.pinai.user.api.resp.UserOutInfo;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserEntityConverter {

    UserQueryReq userQueryEntityToReq(UserQueryEntity userQueryEntity);

    UserEntity userOutInfoToEntity(UserOutInfo userOutInfo);

    List<UserEntity> userOutInfoListToEntities(List<UserOutInfo> userOutInfoList);

}
