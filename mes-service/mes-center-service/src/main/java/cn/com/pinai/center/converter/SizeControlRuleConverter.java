package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.SizeControlRuleAddReq;
import cn.com.pinai.center.bean.api.req.SizeControlRuleEditReq;
import cn.com.pinai.center.bean.api.req.SizeControlRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.SizeControlRuleOutInfo;
import cn.com.pinai.center.bean.dataobject.SizeControlRuleDO;
import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SizeControlRuleConverter extends EntityDoConverter<SizeControlRuleEntity, SizeControlRuleDO>, EntityOutConverter<SizeControlRuleEntity, SizeControlRuleOutInfo> {

    SizeControlRuleEntity sizeControlRuleAddToEntity(SizeControlRuleAddReq sizeControlRuleAddReq);

    SizeControlRuleQueryEntity sizeControlRuleQueryToEntity(SizeControlRulePageQueryReq sizeControlRulePageQueryReq);

    SizeControlRuleEntity sizeControlRuleEditToEntity(SizeControlRuleEditReq sizeControlRuleEditReq);
}
