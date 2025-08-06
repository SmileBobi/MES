package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsQueryEntity;
import cn.com.pinai.center.bean.api.resp.PackageRecordsOutput;
import cn.com.pinai.center.bean.api.req.PackageRecordsAddReq;
import cn.com.pinai.center.bean.api.req.PackageRecordsEditReq;
import cn.com.pinai.center.bean.dataobject.PackageRecordsDO;
import cn.com.pinai.center.bean.api.req.PackageRecordsPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface PackageRecordsConverter extends EntityDoConverter<PackageRecordsEntity, PackageRecordsDO>,
        EntityOutConverter<PackageRecordsEntity, PackageRecordsOutput> {

    PackageRecordsEntity packageRecordsDOAddToEntity(PackageRecordsAddReq packageRecordsAddReq);

    PackageRecordsEntity packageRecordsDOEditToEntity(PackageRecordsEditReq packageRecordsEditReq);

    PackageRecordsQueryEntity packageRecordsDOQueryToEntity(PackageRecordsPageQueryReq packageRecordsPageQueryReq);

}