package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PrWpEquipmentAddReq;
import cn.com.pinai.center.bean.api.req.PrWpEquipmentEditReq;
import cn.com.pinai.center.bean.api.req.PrWpEquipmentPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PrWpEquipmentOutput;
import cn.com.pinai.center.bean.dataobject.PrWpEquipmentDO;
import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PrWpEquipmentConverter extends EntityDoConverter<PrWpEquipmentEntity, PrWpEquipmentDO>,
        EntityOutConverter<PrWpEquipmentEntity, PrWpEquipmentOutput> {

    PrWpEquipmentEntity prWpEquipmentDOAddToEntity(PrWpEquipmentAddReq tPrWpEquipmentAddReq);

    PrWpEquipmentEntity prWpEquipmentDOEditToEntity(PrWpEquipmentEditReq tPrWpEquipmentEditReq);

    PrWpEquipmentQueryEntity prWpEquipmentDOQueryToEntity(PrWpEquipmentPageQueryReq prWpEquipmentPageQueryReq);
}