package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MesCustomMaterialComparisonAddReq;
import cn.com.pinai.center.bean.api.req.MesCustomMaterialComparisonEditReq;
import cn.com.pinai.center.bean.api.req.MesCustomMaterialComparisonPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MesCustomMaterialComparisonOutInfo;
import cn.com.pinai.center.bean.dataobject.MesCustomMaterialComparisonDO;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MesCustomMaterialComparisonConverter
        extends EntityDoConverter<MesCustomMaterialComparisonEntity, MesCustomMaterialComparisonDO>,
        EntityOutConverter<MesCustomMaterialComparisonEntity, MesCustomMaterialComparisonOutInfo> {

    MesCustomMaterialComparisonEntity customMaterialComparisonAddToEntity(MesCustomMaterialComparisonAddReq customMaterialComparisonAddReq);

    MesCustomMaterialComparisonEntity customMaterialComparisonEditToEntity(MesCustomMaterialComparisonEditReq customMaterialComparisonEditReq);

    MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryToEntity(MesCustomMaterialComparisonPageQueryReq customMaterialComparisonPageQueryReq);

}
