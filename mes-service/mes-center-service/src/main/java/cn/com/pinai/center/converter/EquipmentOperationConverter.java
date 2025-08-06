package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.EquipmentOperationAddReq;
import cn.com.pinai.center.bean.api.resp.EquipmentOperationOutput;
import cn.com.pinai.center.bean.entity.EquipmentOperationEntity;
import cn.com.pinai.center.bean.entity.EquipmentOperationQueryEntity;
import cn.com.pinai.center.bean.api.req.EquipmentOperationEditReq;
import cn.com.pinai.center.bean.dataobject.EquipmentOperationDO;
import cn.com.pinai.center.bean.api.req.EquipmentOperationPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipmentOperationConverter extends EntityDoConverter<EquipmentOperationEntity, EquipmentOperationDO>, EntityOutConverter<EquipmentOperationEntity, EquipmentOperationOutput> {

    EquipmentOperationEntity equipmentOperationDOAddToEntity(EquipmentOperationAddReq equipmentOperationAddReq);

    EquipmentOperationEntity equipmentOperationDOEditToEntity(EquipmentOperationEditReq equipmentOperationEditReq);

    EquipmentOperationQueryEntity equipmentOperationDOQueryToEntity(EquipmentOperationPageQueryReq equipmentOperationPageQueryReq);

}