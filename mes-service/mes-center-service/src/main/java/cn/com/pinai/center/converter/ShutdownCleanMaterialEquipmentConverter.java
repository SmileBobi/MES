package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialEquipmentAddReq;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialEquipmentQueryReq;
import cn.com.pinai.center.bean.api.resp.ShutdownCleanMaterialEquipmentOutInfo;
import cn.com.pinai.center.bean.dataobject.ShutdownCleanMaterialEquipmentDO;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ShutdownCleanMaterialEquipmentConverter extends EntityDoConverter<ShutdownCleanMaterialEquipmentEntity, ShutdownCleanMaterialEquipmentDO>, EntityOutConverter<ShutdownCleanMaterialEquipmentEntity, ShutdownCleanMaterialEquipmentOutInfo> {

    ShutdownCleanMaterialEquipmentEntity addReqToShutdownCleanMaterialEquipment(ShutdownCleanMaterialEquipmentAddReq shutdownCleanMaterialEquipmentAddReq);

    ShutdownCleanMaterialEquipmentQueryEntity shutdownCleanMaterialEquipmentQueryToEntity(ShutdownCleanMaterialEquipmentQueryReq queryReq);

}
