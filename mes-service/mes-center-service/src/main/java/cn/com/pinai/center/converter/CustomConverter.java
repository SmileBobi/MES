package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CustomAddReq;
import cn.com.pinai.center.bean.api.req.CustomEditReq;
import cn.com.pinai.center.bean.api.req.CustomPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.dataobject.CustomDO;
import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomImportEntity;
import cn.com.pinai.center.bean.entity.CustomQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportCustom;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CustomConverter
        extends EntityDoConverter<CustomEntity, CustomDO>,
        EntityOutConverter<CustomEntity, CustomOutInfo> {

    CustomEntity customAddToEntity(CustomAddReq customAddReq);

    CustomQueryEntity customQueryToEntity(CustomPageQueryReq customPageQueryReq);
    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    CustomImportEntity importDataToEntity(ExcelImportCustom data);

    CustomEntity customEditToEntity(CustomEditReq customEditReq);
}
