package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialAddReq;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialEditReq;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialQueryReq;
import cn.com.pinai.center.bean.api.resp.ShutdownCleanMaterialOutInfo;
import cn.com.pinai.center.bean.dataobject.ShutdownCleanMaterialDO;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ShutdownCleanMaterialConverter extends EntityDoConverter<ShutdownCleanMaterialEntity, ShutdownCleanMaterialDO>, EntityOutConverter<ShutdownCleanMaterialEntity, ShutdownCleanMaterialOutInfo> {

    ShutdownCleanMaterialEntity addReqToShutdownCleanMaterial(ShutdownCleanMaterialAddReq shutdownCleanMaterialAddReq);

    ShutdownCleanMaterialEntity editReqToShutdownCleanMaterial(ShutdownCleanMaterialEditReq shutdownCleanMaterialEditReq);

    ShutdownCleanMaterialQueryEntity shutdownCleanMaterialQueryToEntity(ShutdownCleanMaterialQueryReq queryReq);

}
