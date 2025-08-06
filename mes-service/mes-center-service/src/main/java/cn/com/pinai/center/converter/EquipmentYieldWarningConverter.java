package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.EquipmentYieldWarningQueryReq;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningQueryEntity;
import cn.com.pinai.center.bean.api.resp.EquipmentYieldWarningOutput;
import cn.com.pinai.center.bean.dataobject.EquipmentYieldWarningDO;
import cn.com.pinai.center.bean.api.req.EquipmentYieldWarningPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipmentYieldWarningConverter extends EntityDoConverter<EquipmentYieldWarningEntity, EquipmentYieldWarningDO>,
        EntityOutConverter<EquipmentYieldWarningEntity, EquipmentYieldWarningOutput> {

    EquipmentYieldWarningQueryEntity equipmentYieldWarningDOQueryToEntity(EquipmentYieldWarningPageQueryReq equipmentYieldWarningPageQueryReq);

    EquipmentYieldWarningQueryEntity equipmentYieldWarningDOQueryToEntity(EquipmentYieldWarningQueryReq equipmentYieldWarningQueryReq);

}