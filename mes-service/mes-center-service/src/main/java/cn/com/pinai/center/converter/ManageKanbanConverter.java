package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.ManageKanbanOutput;
import cn.com.pinai.center.bean.dataobject.ManageKanbanDO;
import cn.com.pinai.center.bean.entity.EquipmentDowntimeHandleEntity;
import cn.com.pinai.center.bean.entity.ManageKanbanEntity;
import cn.com.pinai.center.bean.entity.ManageKanbanQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ManageKanbanConverter extends EntityDoConverter<ManageKanbanEntity, ManageKanbanDO>,
        EntityOutConverter<ManageKanbanEntity, ManageKanbanOutput> {

    ManageKanbanEntity manageKanbanDOAddToEntity(ManageKanbanAddReq manageKanbanAddReq);

    ManageKanbanEntity manageKanbanDOEditToEntity(ManageKanbanEditReq manageKanbanEditReq);

    ManageKanbanQueryEntity manageKanbanDOQueryToEntity(ManageKanbanPageQueryReq manageKanbanPageQueryReq);

    EquipmentDowntimeHandleEntity equipmentDowntimeHandleReqToEntity(EquipmentDowntimeHandleReq equipmentDowntimeHandleReq);

    ManageKanbanQueryEntity manageKanbanQueryReqToEntity(ManageKanbanQueryReq manageKanbanQueryReq);
}