package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoGaugeUpkeepAddReq;
import cn.com.pinai.center.bean.api.req.TcoGaugeUpkeepEditReq;
import cn.com.pinai.center.bean.api.req.TcoGaugeUpkeepPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeUpkeepOutput;
import cn.com.pinai.center.bean.dataobject.TcoGaugeUpkeepDO;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoGaugeUpkeepConverter extends EntityDoConverter<TcoGaugeUpkeepEntity, TcoGaugeUpkeepDO>,
        EntityOutConverter<TcoGaugeUpkeepEntity, TcoGaugeUpkeepOutput> {

    TcoGaugeUpkeepEntity gaugeUpkeepDOAddToEntity(TcoGaugeUpkeepAddReq gaugeUpkeepAddReq);

    TcoGaugeUpkeepEntity gaugeUpkeepDOEditToEntity(TcoGaugeUpkeepEditReq gaugeUpkeepEditReq);

    TcoGaugeUpkeepQueryEntity gaugeUpkeepDOQueryToEntity(TcoGaugeUpkeepPageQueryReq gaugeUpkeepPageQueryReq);

}