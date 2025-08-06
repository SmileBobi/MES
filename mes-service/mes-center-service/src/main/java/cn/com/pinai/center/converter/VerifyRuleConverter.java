package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.VerifyRuleAddReq;
import cn.com.pinai.center.bean.api.req.VerifyRuleEditReq;
import cn.com.pinai.center.bean.api.req.VerifyRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.VerifyRuleOutput;
import cn.com.pinai.center.bean.dataobject.VerifyRuleDO;
import cn.com.pinai.center.bean.entity.VerifyRuleEntity;
import cn.com.pinai.center.bean.entity.VerifyRuleQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VerifyRuleConverter extends EntityDoConverter<VerifyRuleEntity, VerifyRuleDO>,
        EntityOutConverter<VerifyRuleEntity, VerifyRuleOutput> {

    VerifyRuleEntity verifyRuleDOAddToEntity(VerifyRuleAddReq verifyRuleAddReq);

    VerifyRuleEntity verifyRuleDOEditToEntity(VerifyRuleEditReq verifyRuleEditReq);

    VerifyRuleQueryEntity verifyRuleDOQueryToEntity(VerifyRulePageQueryReq verifyRulePageQueryReq);

}