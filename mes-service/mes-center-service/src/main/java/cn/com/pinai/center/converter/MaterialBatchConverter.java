package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialBatchAddReq;
import cn.com.pinai.center.bean.api.req.MaterialBatchEditReq;
import cn.com.pinai.center.bean.api.req.MaterialBatchPageQueryReq;
import cn.com.pinai.center.bean.api.req.MaterialBatchSwitchReq;
import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.api.resp.MaterialBatchOutput;
import cn.com.pinai.center.bean.dataobject.MaterialBatchDO;
import cn.com.pinai.center.bean.entity.MaterialBatchEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchSwitchEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MaterialBatchConverter extends EntityDoConverter<MaterialBatchEntity, MaterialBatchDO>,
        EntityOutConverter<MaterialBatchEntity, MaterialBatchOutput> {

    MaterialBatchEntity materialBatchDOAddToEntity(MaterialBatchAddReq materialBatchAddReq);

    MaterialBatchEntity materialBatchDOEditToEntity(MaterialBatchEditReq materialBatchEditReq);

    MaterialBatchQueryEntity materialBatchDOQueryToEntity(MaterialBatchPageQueryReq materialBatchPageQueryReq);

    MaterialBatchSwitchEntity switchReqToEntity(MaterialBatchSwitchReq materialBatchSwitchReq);

    MaterialBatchCacheOutput entityToCacheOut(MaterialBatchEntity entity);
}