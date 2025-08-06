package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.FixedAssetAddReq;
import cn.com.pinai.center.bean.api.req.FixedAssetEditReq;
import cn.com.pinai.center.bean.api.req.FixedAssetPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FixedAssetOutput;
import cn.com.pinai.center.bean.dataobject.FixedAssetDO;
import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.bean.entity.FixedAssetQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportFixedAsset;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface FixedAssetConverter extends EntityDoConverter<FixedAssetEntity, FixedAssetDO>,
        EntityOutConverter<FixedAssetEntity, FixedAssetOutput> {

    FixedAssetEntity fixedAssetDOAddToEntity(FixedAssetAddReq fixedAssetAddReq);

    FixedAssetEntity fixedAssetDOEditToEntity(FixedAssetEditReq fixedAssetEditReq);

    FixedAssetQueryEntity fixedAssetDOQueryToEntity(FixedAssetPageQueryReq fixedAssetPageQueryReq);

    @Mappings({
            @Mapping(target = "enableDate", expression = "java(java.time.LocalDate.parse(data.getEnableDate()))" ),
    })
    FixedAssetEntity importDataToEntity(ExcelImportFixedAsset data);
}