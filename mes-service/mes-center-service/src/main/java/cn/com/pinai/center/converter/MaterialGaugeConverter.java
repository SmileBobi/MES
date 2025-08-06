package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialGaugeAddReq;
import cn.com.pinai.center.bean.api.req.MaterialGaugeEditReq;
import cn.com.pinai.center.bean.api.req.MaterialGaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialGaugeOutput;
import cn.com.pinai.center.bean.dataobject.MaterialGaugeDO;
import cn.com.pinai.center.bean.entity.MaterialGaugeEntity;
import cn.com.pinai.center.bean.entity.MaterialGaugeQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MaterialGaugeConverter extends EntityDoConverter<MaterialGaugeEntity, MaterialGaugeDO>,
        EntityOutConverter<MaterialGaugeEntity, MaterialGaugeOutput> {

    MaterialGaugeEntity materialGaugeDOAddToEntity(MaterialGaugeAddReq materialGaugeAddReq);

    MaterialGaugeEntity materialGaugeDOEditToEntity(MaterialGaugeEditReq materialGaugeEditReq);

    MaterialGaugeQueryEntity materialGaugeDOQueryToEntity(MaterialGaugePageQueryReq materialGaugePageQueryReq);

}