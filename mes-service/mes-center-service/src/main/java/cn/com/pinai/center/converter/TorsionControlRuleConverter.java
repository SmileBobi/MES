package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TorsionControlRuleAddReq;
import cn.com.pinai.center.bean.api.req.TorsionControlRuleEditReq;
import cn.com.pinai.center.bean.api.req.TorsionControlRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TorsionControlRuleOutInfo;
import cn.com.pinai.center.bean.dataobject.TorsionControlRuleDO;
import cn.com.pinai.center.bean.entity.TorsionControlRuleEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TorsionControlRuleConverter extends EntityDoConverter<TorsionControlRuleEntity, TorsionControlRuleDO>, EntityOutConverter<TorsionControlRuleEntity, TorsionControlRuleOutInfo> {

    TorsionControlRuleEntity torsionControlRuleAddToEntity(TorsionControlRuleAddReq torsionControlRuleAddReq);

    TorsionControlRuleQueryEntity torsionControlRuleQueryToEntity(TorsionControlRulePageQueryReq torsionControlRulePageQueryReq);

    TorsionControlRuleEntity torsionControlRuleEditToEntity(TorsionControlRuleEditReq torsionControlRuleEditReq);
}
