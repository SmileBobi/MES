package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.SolderPadMaterialPointPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SolderPadMaterialPointOutInfo;
import cn.com.pinai.center.bean.dataobject.SolderPadMaterialPointDO;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SolderPadMaterialPointConverter extends EntityDoConverter<SolderPadMaterialPointEntity, SolderPadMaterialPointDO>, EntityOutConverter<SolderPadMaterialPointEntity, SolderPadMaterialPointOutInfo> {

    SolderPadMaterialPointQueryEntity solderPadMaterialPointQueryToEntity(SolderPadMaterialPointPageQueryReq solderPadMaterialPointPageQueryReq);

}
