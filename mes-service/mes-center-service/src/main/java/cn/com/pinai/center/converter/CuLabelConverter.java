package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CuLabelAddReq;
import cn.com.pinai.center.bean.api.req.CuLabelEditReq;
import cn.com.pinai.center.bean.api.req.CuLabelPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CuLabelOutput;
import cn.com.pinai.center.bean.dataobject.CuLabelDO;
import cn.com.pinai.center.bean.entity.CuLabelEntity;
import cn.com.pinai.center.bean.entity.CuLabelQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CuLabelConverter extends EntityDoConverter<CuLabelEntity, CuLabelDO>,
        EntityOutConverter<CuLabelEntity, CuLabelOutput> {

    CuLabelEntity cuLabelDOAddToEntity(CuLabelAddReq cuLabelAddReq);

    CuLabelEntity cuLabelDOEditToEntity(CuLabelEditReq cuLabelEditReq);

    CuLabelQueryEntity cuLabelDOQueryToEntity(CuLabelPageQueryReq cuLabelPageQueryReq);

}