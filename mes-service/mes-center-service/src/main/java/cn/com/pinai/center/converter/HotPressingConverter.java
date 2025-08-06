package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.HotPressingAddReq;
import cn.com.pinai.center.bean.api.req.HotPressingPageQueryReq;
import cn.com.pinai.center.bean.api.resp.HotPressingOutput;
import cn.com.pinai.center.bean.dataobject.HotPressingDO;
import cn.com.pinai.center.bean.entity.HotPressingEntity;
import cn.com.pinai.center.bean.entity.HotPressingQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotPressingConverter extends EntityDoConverter<HotPressingEntity, HotPressingDO>, EntityOutConverter<HotPressingEntity, HotPressingOutput> {

    HotPressingEntity hotPressingAddToEntity(HotPressingAddReq hotPressingAddReq);

    HotPressingQueryEntity hotPressingQueryToEntity(HotPressingPageQueryReq hotPressingPageQueryReq);

}
