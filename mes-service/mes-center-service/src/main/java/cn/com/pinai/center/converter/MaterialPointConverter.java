package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialPointPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialPointOutInfo;
import cn.com.pinai.center.bean.dataobject.MaterialPointDO;
import cn.com.pinai.center.bean.entity.MaterialPointEntity;
import cn.com.pinai.center.bean.entity.MaterialPointQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MaterialPointConverter extends EntityDoConverter<MaterialPointEntity, MaterialPointDO>, EntityOutConverter<MaterialPointEntity, MaterialPointOutInfo> {

    MaterialPointQueryEntity materialPointQueryToEntity(MaterialPointPageQueryReq materialPointPageQueryReq);

}
