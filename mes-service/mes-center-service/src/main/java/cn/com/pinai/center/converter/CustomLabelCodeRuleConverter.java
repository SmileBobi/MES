package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.CustomLabelCodeRuleOutInfo;
import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.dataobject.CustomDO;
import cn.com.pinai.center.bean.dataobject.CustomLabelCodeRuleDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CustomLabelCodeRuleConverter
        extends EntityDoConverter<CustomLabelCodeRuleEntity, CustomLabelCodeRuleDO>,
        EntityOutConverter<CustomLabelCodeRuleEntity, CustomLabelCodeRuleOutInfo> {

    CustomLabelCodeRuleEntity CustomLabelCodeRuleAddToEntity(CustomLabelCodeRuleAddReq CustomLabelCodeRuleAddReq);

    CustomLabelCodeRuleQueryEntity CustomLabelCodeRuleQueryToEntity(CustomLabelCodeRulePageQueryReq CustomLabelCodeRulePageQueryReq);

    CustomLabelCodeRuleEntity CustomLabelCodeRuleEditToEntity(CustomLabelCodeRuleEditReq CustomLabelCodeRuleEditReq);
}
