package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PullTestDataAddReq;
import cn.com.pinai.center.bean.api.req.PullTestDataEditReq;
import cn.com.pinai.center.bean.api.req.PullTestDataPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PullTestDataOutInfo;
import cn.com.pinai.center.bean.dataobject.PullTestDataDO;
import cn.com.pinai.center.bean.entity.PullTestDataEntity;
import cn.com.pinai.center.bean.entity.PullTestDataImportEntity;
import cn.com.pinai.center.bean.entity.PullTestDataQueryEntity;
import cn.com.pinai.center.bean.entity.SizeTestDataImportEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportPullTestData;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PullTestDataConverter extends EntityDoConverter<PullTestDataEntity, PullTestDataDO>, EntityOutConverter<PullTestDataEntity, PullTestDataOutInfo> {

    PullTestDataEntity pullTestDataAddToEntity(PullTestDataAddReq pullTestDataAddReq);

    PullTestDataQueryEntity pullTestDataQueryToEntity(PullTestDataPageQueryReq pullTestDataPageQueryReq);

    PullTestDataEntity pullTestDataEditToEntity(PullTestDataEditReq pullTestDataEditReq);

    @Mappings({
            @Mapping(source = "testTime", target = "createTime"),
            @Mapping(source = "userId", target = "createUser")
    })
    PullTestDataImportEntity importDataToEntity(ExcelImportPullTestData data);

    @Mappings({
            @Mapping(source = "testTime", target = "createTime"),
            @Mapping(source = "userId", target = "createUser")
    })
    List<PullTestDataImportEntity> importDatasToEntitys(List<ExcelImportPullTestData> data);
}
