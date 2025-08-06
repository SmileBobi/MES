package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.entity.MaterialProductEntity;
import cn.com.pinai.center.bean.entity.MaterialProductQueryEntity;
import cn.com.pinai.center.bean.api.resp.MaterialProductOutput;
import cn.com.pinai.center.bean.api.req.MaterialProductAddReq;
import cn.com.pinai.center.bean.api.req.MaterialProductEditReq;
import cn.com.pinai.center.bean.dataobject.MaterialProductDO;
import cn.com.pinai.center.bean.api.req.MaterialProductPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface MaterialProductConverter extends EntityDoConverter<MaterialProductEntity, MaterialProductDO>,
        EntityOutConverter<MaterialProductEntity, MaterialProductOutput> {

    MaterialProductEntity materialProductDOAddToEntity(MaterialProductAddReq materialProductAddReq);

    MaterialProductEntity materialProductDOEditToEntity(MaterialProductEditReq materialProductEditReq);

    MaterialProductQueryEntity materialProductDOQueryToEntity(MaterialProductPageQueryReq materialProductPageQueryReq);

}