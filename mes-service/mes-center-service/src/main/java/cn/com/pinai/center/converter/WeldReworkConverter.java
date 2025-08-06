package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.WeldReworkPageQueryReq;
import cn.com.pinai.center.bean.api.req.WeldReworkReq;
import cn.com.pinai.center.bean.api.resp.WeldReworkOutput;
import cn.com.pinai.center.bean.dataobject.WeldReworkDO;
import cn.com.pinai.center.bean.entity.WeldReworkEntity;
import cn.com.pinai.center.bean.entity.WeldReworkQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WeldReworkConverter extends EntityDoConverter<WeldReworkEntity, WeldReworkDO>,
        EntityOutConverter<WeldReworkEntity, WeldReworkOutput> {

    WeldReworkEntity weldReworkReqToScanCodeReportEntity(WeldReworkReq weldReworkReq);

    WeldReworkQueryEntity weldReworkDOQueryToEntity(WeldReworkPageQueryReq weldReworkPageQueryReq);

}
