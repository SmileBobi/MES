package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CheckReq;
import cn.com.pinai.center.bean.entity.CheckEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CheckConverter {

    CheckEntity checkReqToEntity(CheckReq req);
}
