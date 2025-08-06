package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PullControlRuleAddReq;
import cn.com.pinai.center.bean.api.req.PullControlRuleEditReq;
import cn.com.pinai.center.bean.api.req.PullControlRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PullControlRuleOutInfo;
import cn.com.pinai.center.bean.dataobject.PullControlRuleDO;
import cn.com.pinai.center.bean.entity.PullControlRuleEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PullControlRuleConverter extends EntityDoConverter<PullControlRuleEntity, PullControlRuleDO>, EntityOutConverter<PullControlRuleEntity, PullControlRuleOutInfo> {

    PullControlRuleEntity pullControlRuleAddToEntity(PullControlRuleAddReq pullControlRuleAddReq);

    PullControlRuleQueryEntity pullControlRuleQueryToEntity(PullControlRulePageQueryReq pullControlRulePageQueryReq);

    PullControlRuleEntity pullControlRuleEditToEntity(PullControlRuleEditReq pullControlRuleEditReq);
}
