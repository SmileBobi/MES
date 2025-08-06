package ${converterPackage};

import ${entityClassPackage}.${entityClassName};
import ${queryEntityPackage}.${queryEntityName};
import ${outputPackage}.${outputName};
import ${addReqPackage}.${addReqClassName};
import ${editReqPackage}.${editReqClassName};
import ${package.Entity}.${entity};
import ${pageQueryPackage}.${pageQueryReqClassName};
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ${converterClassName} extends EntityDoConverter<${entityClassName}, ${entity}>,
        EntityOutConverter<${entityClassName}, ${outputName}> {

    ${entityClassName} ${entity? uncap_first}AddToEntity(${addReqClassName} ${addReqClassName? uncap_first});

    ${entityClassName} ${entity? uncap_first}EditToEntity(${editReqClassName} ${editReqClassName? uncap_first});

    ${queryEntityName} ${entity? uncap_first}QueryToEntity(${pageQueryReqClassName} ${pageQueryReqClassName?
uncap_first});

}