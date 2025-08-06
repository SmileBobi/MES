package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.SizeTestDataAddReq;
import cn.com.pinai.center.bean.api.req.SizeTestDataEditReq;
import cn.com.pinai.center.bean.api.req.SizeTestDataPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SizeTestDataOutInfo;
import cn.com.pinai.center.bean.dataobject.SizeTestDataDO;
import cn.com.pinai.center.bean.entity.ProcessRouteImportEntity;
import cn.com.pinai.center.bean.entity.SizeTestDataEntity;
import cn.com.pinai.center.bean.entity.SizeTestDataImportEntity;
import cn.com.pinai.center.bean.entity.SizeTestDataQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportProcessRoute;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SizeTestDataConverter extends EntityDoConverter<SizeTestDataEntity, SizeTestDataDO>, EntityOutConverter<SizeTestDataEntity, SizeTestDataOutInfo> {

    SizeTestDataEntity sizeTestDataAddToEntity(SizeTestDataAddReq sizeTestDataAddReq);

    SizeTestDataQueryEntity sizeTestDataQueryToEntity(SizeTestDataPageQueryReq sizeTestDataPageQueryReq);

    SizeTestDataEntity sizeTestDataEditToEntity(SizeTestDataEditReq sizeTestDataEditReq);

    @Mappings({
            @Mapping(source = "testTime", target = "createTime"),
            @Mapping(source = "userId", target = "createUser")
    })
    SizeTestDataImportEntity importDataToEntity(ExcelImportSizeTestData data);

    @Mappings({
            @Mapping(source = "testTime", target = "createTime"),
            @Mapping(source = "userId", target = "createUser")
    })
    List<SizeTestDataImportEntity> importDatasToEntitys(List<ExcelImportSizeTestData> data);
}
