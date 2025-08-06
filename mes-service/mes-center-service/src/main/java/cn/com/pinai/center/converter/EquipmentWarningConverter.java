package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.EquipmentWarningOutput;
import cn.com.pinai.center.bean.dataobject.EquipmentWarningDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipmentWarningConverter extends EntityDoConverter<EquipmentWarningEntity, EquipmentWarningDO>,
        EntityOutConverter<EquipmentWarningEntity, EquipmentWarningOutput> {

        EquipmentWarningEntity addReqToEntity(EquipmentWarningAddReq req);
        EquipmentWarningQueryEntity equipmentWarningDOQueryToEntity(EquipmentWarningPageQueryReq equipmentWarningPageQueryReq);

}