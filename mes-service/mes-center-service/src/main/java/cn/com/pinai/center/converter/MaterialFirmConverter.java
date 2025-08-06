package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialFirmAddReq;
import cn.com.pinai.center.bean.api.req.MaterialFirmEditReq;
import cn.com.pinai.center.bean.api.req.MaterialFirmPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialFirmOutInfo;
import cn.com.pinai.center.bean.dataobject.MaterialFirmDO;
import cn.com.pinai.center.bean.entity.MaterialFirmEntity;
import cn.com.pinai.center.bean.entity.MaterialFirmQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MaterialFirmConverter extends EntityDoConverter<MaterialFirmEntity, MaterialFirmDO>, EntityOutConverter<MaterialFirmEntity, MaterialFirmOutInfo> {

    MaterialFirmEntity materialFirmAddToEntity(MaterialFirmAddReq materialFirmAddReq);

    MaterialFirmQueryEntity materialFirmQueryToEntity(MaterialFirmPageQueryReq materialFirmPageQueryReq);

    MaterialFirmEntity materialFirmEditToEntity(MaterialFirmEditReq materialFirmEditReq);

}
