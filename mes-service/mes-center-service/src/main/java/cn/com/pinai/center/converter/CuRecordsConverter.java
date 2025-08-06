package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CuRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CuRecordsOutInfo;
import cn.com.pinai.center.bean.dataobject.TCuRecords;
import cn.com.pinai.center.bean.entity.CuRecordsEntity;
import cn.com.pinai.center.bean.entity.CuRecordsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CuRecordsConverter extends EntityDoConverter<CuRecordsEntity, TCuRecords>, EntityOutConverter<CuRecordsEntity, CuRecordsOutInfo> {


    CuRecordsQueryEntity cuRecordsQueryToEntity(CuRecordsPageQueryReq cuRecordsPageQueryReq);

}
