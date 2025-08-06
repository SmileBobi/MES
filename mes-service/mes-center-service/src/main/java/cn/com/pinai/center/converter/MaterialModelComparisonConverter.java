package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialModelComparisonAddReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonEditReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonQueryReq;
import cn.com.pinai.center.bean.dataobject.MaterialModelComparisonDo;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonEntity;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.center.bean.api.resp.MaterialModelComparisonOutInfo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MaterialModelComparisonConverter extends EntityDoConverter<MaterialModelComparisonEntity, MaterialModelComparisonDo>, EntityOutConverter<MaterialModelComparisonEntity, MaterialModelComparisonOutInfo> {

    MaterialModelComparisonEntity addToEntity(MaterialModelComparisonAddReq req);

    MaterialModelComparisonEntity editToEntity(MaterialModelComparisonEditReq req);

    MaterialModelComparisonQueryEntity queryToEntity(MaterialModelComparisonQueryReq req);

}
