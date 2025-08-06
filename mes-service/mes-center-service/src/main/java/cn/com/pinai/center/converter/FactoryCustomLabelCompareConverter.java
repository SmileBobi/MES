package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.FactoryCustomLabelCompareAddReq;
import cn.com.pinai.center.bean.api.req.FactoryCustomLabelCompareQueryReq;
import cn.com.pinai.center.bean.api.req.FactoryCustomLabelCompareUpdateReq;
import cn.com.pinai.center.bean.api.resp.FactoryCustomLabelCompareOutInfo;
import cn.com.pinai.center.bean.dataobject.FactoryCustomLabelCompareDO;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FactoryCustomLabelCompareConverter extends EntityDoConverter<FactoryCustomLabelCompareEntity, FactoryCustomLabelCompareDO>, EntityOutConverter<FactoryCustomLabelCompareEntity, FactoryCustomLabelCompareOutInfo> {

    FactoryCustomLabelCompareEntity addReqToFactoryCustomLabelCompare(FactoryCustomLabelCompareAddReq addReq);

    FactoryCustomLabelCompareEntity updateReqToFactoryCustomLabelCompare(FactoryCustomLabelCompareUpdateReq updateReq);

    FactoryCustomLabelCompareQueryEntity factoryCustomLabelCompareToEntity(FactoryCustomLabelCompareQueryReq queryReq);

}
