package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ScanPackageRecordsAddReq;
import cn.com.pinai.center.bean.api.req.ScanPackageRecordsEditReq;
import cn.com.pinai.center.bean.api.req.ScanPackageRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScanPackageRecordsOutput;
import cn.com.pinai.center.bean.dataobject.ScanPackageRecordsDO;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsEntity;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ScanPackageRecordsConverter extends EntityDoConverter<ScanPackageRecordsEntity, ScanPackageRecordsDO>,
        EntityOutConverter<ScanPackageRecordsEntity, ScanPackageRecordsOutput> {

    ScanPackageRecordsEntity packageRecordsDOAddToEntity(ScanPackageRecordsAddReq packageRecordsAddReq);

    ScanPackageRecordsEntity packageRecordsDOEditToEntity(ScanPackageRecordsEditReq packageRecordsEditReq);

    ScanPackageRecordsQueryEntity packageRecordsDOQueryToEntity(ScanPackageRecordsPageQueryReq packageRecordsPageQueryReq);

}