package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialQueryReq;
import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialImportEntity;
import cn.com.pinai.center.bean.entity.MaterialQueryEntity;
import cn.com.pinai.center.bean.entity.excelDto.MaterialExcelDto;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface MaterialConverter extends EntityDoConverter<MaterialEntity, MaterialDo>, EntityOutConverter<MaterialEntity, MaterialOutInfo> {

    MaterialConverter INSTANCE = Mappers.getMapper(MaterialConverter.class);

    MaterialEntity excelDtoToMaterialEntity(MaterialExcelDto materialExcelDto);

    MaterialDo excelDtoToMaterialDo(MaterialExcelDto materialExcelDto);

    MaterialQueryEntity reqToMaterialQueryEntity(MaterialQueryReq materialQueryReq);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    MaterialImportEntity importDataToEntity(ExcelImportMaterial data);
}
