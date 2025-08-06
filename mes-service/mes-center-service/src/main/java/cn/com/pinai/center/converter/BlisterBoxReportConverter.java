package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.BlisterBoxReceiveDataReq;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportAddReq;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportEditReq;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.BlisterBoxReportOutput;
import cn.com.pinai.center.bean.dataobject.BlisterBoxReportDO;
import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.bean.entity.BlisterBoxReportQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportBlisterBoxReport;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface BlisterBoxReportConverter extends EntityDoConverter<BlisterBoxReportEntity, BlisterBoxReportDO>,
        EntityOutConverter<BlisterBoxReportEntity, BlisterBoxReportOutput> {

    BlisterBoxReportEntity blisterBoxReportDOAddToEntity(BlisterBoxReportAddReq blisterBoxReportAddReq);

    BlisterBoxReportEntity blisterBoxReportDOEditToEntity(BlisterBoxReportEditReq blisterBoxReportEditReq);

    BlisterBoxReportQueryEntity blisterBoxReportDOQueryToEntity(BlisterBoxReportPageQueryReq blisterBoxReportPageQueryReq);

    BlisterBoxReportEntity blisterBoxReceiveDOToEntity(BlisterBoxReceiveDataReq blisterBoxReceiveDataReq);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(source = "userId", target = "createUser"),
            @Mapping(source = "userId", target = "operationUser"),
            @Mapping(source = "userId", target = "updateUser")
    })
    BlisterBoxReportEntity blisterBoxImportToEntity(ExcelImportBlisterBoxReport data);
}