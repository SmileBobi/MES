package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TorsionTestDataAddReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataEditReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataPageQueryReq;
import cn.com.pinai.center.bean.api.resp.TorsionTestDataOutInfo;
import cn.com.pinai.center.bean.dataobject.TorsionTestDataDO;
import cn.com.pinai.center.bean.entity.SizeTestDataImportEntity;
import cn.com.pinai.center.bean.entity.TorsionTestDataEntity;
import cn.com.pinai.center.bean.entity.TorsionTestDataImportEntity;
import cn.com.pinai.center.bean.entity.TorsionTestDataQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.api.excel.ExcelImportTorsionTestData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TorsionTestDataConverter extends EntityDoConverter<TorsionTestDataEntity, TorsionTestDataDO>, EntityOutConverter<TorsionTestDataEntity, TorsionTestDataOutInfo> {

    TorsionTestDataEntity torsionTestDataAddToEntity(TorsionTestDataAddReq torsionTestDataAddReq);

    TorsionTestDataQueryEntity torsionTestDataQueryToEntity(TorsionTestDataPageQueryReq torsionTestDataPageQueryReq);

    TorsionTestDataEntity torsionTestDataEditToEntity(TorsionTestDataEditReq torsionTestDataEditReq);

    @Mappings({
            @Mapping(source = "testTime", target = "createTime"),
            @Mapping(source = "userId", target = "createUser")
    })
    TorsionTestDataImportEntity importDataToEntity(ExcelImportTorsionTestData data);

    @Mappings({
            @Mapping(source = "testTime", target = "createTime"),
            @Mapping(source = "userId", target = "createUser")
    })
    List<TorsionTestDataImportEntity> importDatasToEntitys(List<ExcelImportTorsionTestData> data);
}
