package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.SerialNumberRuleAddReq;
import cn.com.pinai.center.bean.api.req.SerialNumberRuleEditReq;
import cn.com.pinai.center.bean.api.req.SerialNumberRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberRuleOutput;
import cn.com.pinai.center.bean.dataobject.SerialNumberRuleDO;
import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SerialNumberRuleConverter extends EntityDoConverter<SerialNumberRuleEntity, SerialNumberRuleDO>,
        EntityOutConverter<SerialNumberRuleEntity, SerialNumberRuleOutput> {

    SerialNumberRuleEntity serialNumberRuleDOAddToEntity(SerialNumberRuleAddReq serialNumberRuleAddReq);

    SerialNumberRuleEntity serialNumberRuleDOEditToEntity(SerialNumberRuleEditReq serialNumberRuleEditReq);

    SerialNumberRuleQueryEntity serialNumberRuleDOQueryToEntity(SerialNumberRulePageQueryReq serialNumberRulePageQueryReq);

}