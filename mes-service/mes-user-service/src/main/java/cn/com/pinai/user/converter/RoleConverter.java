package cn.com.pinai.user.converter;

import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.resp.RoleOutInfo;
import cn.com.pinai.user.bean.api.req.RoleAddReq;
import cn.com.pinai.user.bean.api.req.RoleEditReq;
import cn.com.pinai.user.bean.api.req.RoleQueryReq;
import cn.com.pinai.user.bean.dataobject.RoleDO;
import cn.com.pinai.user.bean.entity.RoleEntity;
import cn.com.pinai.user.bean.entity.RoleQueryEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleConverter extends EntityDoConverter<RoleEntity, RoleDO>, EntityOutConverter<RoleEntity, RoleOutInfo> {

    RoleEntity addReqToEntity(RoleAddReq req);

    RoleEntity editReqToEntity(RoleEditReq req);

    RoleQueryEntity reqToQueryEntity(RoleQueryReq req);
}
