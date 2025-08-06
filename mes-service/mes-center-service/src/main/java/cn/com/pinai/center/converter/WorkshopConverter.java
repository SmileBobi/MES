package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.AddWorkshopReq;
import cn.com.pinai.center.bean.api.req.UpdateWorkshopReq;
import cn.com.pinai.center.bean.api.req.WorkshopQueryReq;
import cn.com.pinai.center.bean.api.resp.WorkshopOutInfo;
import cn.com.pinai.center.bean.dataobject.WorkshopDO;
import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.bean.entity.WorkshopQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WorkshopConverter extends BatchConverter, EntityDoConverter<WorkshopEntity, WorkshopDO>, EntityOutConverter<WorkshopEntity, WorkshopOutInfo> {

    WorkshopEntity addReqToWorkshop(AddWorkshopReq workshopReqReq);

    /**
     * 更新要求的车间
     *
     * @param workshopReqReq 车间要求的要求
     * @return {@link WorkshopEntity}
     */
    WorkshopEntity updateReqToWorkshop(UpdateWorkshopReq workshopReqReq);

    WorkshopQueryEntity workshopQueryToEntity(WorkshopQueryReq req);
}
