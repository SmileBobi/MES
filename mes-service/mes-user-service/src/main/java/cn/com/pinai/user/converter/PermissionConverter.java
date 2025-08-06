package cn.com.pinai.user.converter;

import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.resp.PermissionOutInfo;
import cn.com.pinai.user.bean.api.req.PermissionAddReq;
import cn.com.pinai.user.bean.api.req.PermissionEditReq;
import cn.com.pinai.user.bean.api.resp.PermissionTreeOutInfo;
import cn.com.pinai.user.bean.dataobject.PermissionDO;
import cn.com.pinai.user.bean.entity.PermissionEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PermissionConverter extends EntityDoConverter<PermissionEntity, PermissionDO>, EntityOutConverter<PermissionEntity, PermissionOutInfo> {


    PermissionEntity addReqToEntity(PermissionAddReq req);

    PermissionEntity editReqToEntity(PermissionEditReq req);

    List<PermissionTreeOutInfo> entityToTreeOutInfo(List<PermissionEntity> entities);

}
