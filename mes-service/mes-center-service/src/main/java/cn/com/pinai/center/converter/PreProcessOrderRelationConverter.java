package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationAddReq;
import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.dataobject.PreProcessOrderRelationDO;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationImportEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportPreProcessOrderRelation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface PreProcessOrderRelationConverter extends EntityDoConverter<PreProcessOrderRelationEntity, PreProcessOrderRelationDO>,
        EntityOutConverter<PreProcessOrderRelationEntity, PreProcessOrderRelationOutput> {

    PreProcessOrderRelationEntity preProcessOrderRelationDOAddToEntity(PreProcessOrderRelationAddReq preProcessOrderRelationAddReq);

    PreProcessOrderRelationQueryEntity preProcessOrderRelationDOQueryToEntity(PreProcessOrderRelationPageQueryReq preProcessOrderRelationPageQueryReq);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    PreProcessOrderRelationImportEntity importDataToEntity(ExcelImportPreProcessOrderRelation data);

    PreProcessOrderRelationEntity importDataEntityToEntity(PreProcessOrderRelationImportEntity entity);

}