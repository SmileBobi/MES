package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ShippingLabelAddReq;
import cn.com.pinai.center.bean.api.req.ShippingLabelQueryReq;
import cn.com.pinai.center.bean.api.resp.ShippingLabelOutInfo;
import cn.com.pinai.center.bean.dataobject.ShippingLabelDO;
import cn.com.pinai.center.bean.entity.ShippingLabelEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ShippingLabelConverter extends EntityDoConverter<ShippingLabelEntity, ShippingLabelDO>, EntityOutConverter<ShippingLabelEntity, ShippingLabelOutInfo> {

    ShippingLabelEntity addReqToShippingLabel(ShippingLabelAddReq shippingLabelAddReq);


    ShippingLabelQueryEntity shippingLabelQueryToEntity(ShippingLabelQueryReq shippingLabelQueryReq);

}
