package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.MachineTypeOutInfo;
import cn.com.pinai.center.bean.dataobject.MachineTypeDO;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MachineTypeConverter extends BatchConverter, EntityDoConverter<MachineTypeEntity, MachineTypeDO>, EntityOutConverter<MachineTypeEntity, MachineTypeOutInfo> {

    MachineTypeEntity addReqToMachineType(MachineTypeAddTypeReq addTypeReq);

    MachineTypeEntity editReqToMachineType(MachineTypeEditReq editReq);

    MachineTypeQueryEntity queryToMachineTypeEntity(MachineTypeQueryReq req);
}
