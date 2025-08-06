package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoResistanceAddReq;
import cn.com.pinai.center.bean.api.req.TcoResistanceEditReq;
import cn.com.pinai.center.bean.api.req.TcoResistancePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoResistanceOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoResistanceDO;
import cn.com.pinai.center.bean.entity.TcoResistanceEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceQueryEntity;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

/**
 * @description TCO电测阻值规则转换器接口
 * @date 2024/11/04
 * author ljz
 */
@Mapper(componentModel = "spring")
public interface TcoResistanceConverter extends EntityDoConverter<TcoResistanceEntity, TcoResistanceDO>, EntityOutConverter<TcoResistanceEntity, TcoResistanceOutInfo> {
    TcoResistanceEntity addToEntity(TcoResistanceAddReq addReq);

    TcoResistanceEntity editToEntity(TcoResistanceEditReq req);

    TcoResistanceQueryEntity queryToEntity(TcoResistancePageQueryReq queryReq);

    BatchEntity batchToEntity(BatchRequest req);
}
