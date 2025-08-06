package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoElectricalMeasurementAddReq;
import cn.com.pinai.center.bean.api.req.TcoElectricalMeasurementEditReq;
import cn.com.pinai.center.bean.api.req.TcoElectricalMeasurementPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoElectricalMeasurementOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoElectricalMeasurementDO;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementEntity;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

/**
 * @description TCO电测数据转换器接口
 * @date 2024/11/05
 * @author ljz
 */
@Mapper(componentModel = "spring")
public interface TcoElectricalMeasurementConverter extends EntityDoConverter<TcoElectricalMeasurementEntity, TcoElectricalMeasurementDO>, EntityOutConverter<TcoElectricalMeasurementEntity, TcoElectricalMeasurementOutInfo> {
    TcoElectricalMeasurementEntity addToEntity(TcoElectricalMeasurementAddReq addReq);

    TcoElectricalMeasurementEntity editToEntity(TcoElectricalMeasurementEditReq req);

    TcoElectricalMeasurementQueryEntity queryToEntity(TcoElectricalMeasurementPageQueryReq queryReq);
}
