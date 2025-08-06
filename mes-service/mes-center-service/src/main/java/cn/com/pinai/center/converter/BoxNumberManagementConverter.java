package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.BoxNumberManagementAddReq;
import cn.com.pinai.center.bean.api.req.BoxNumberManagementEditReq;
import cn.com.pinai.center.bean.api.req.BoxNumberManagementPageQueryReq;
import cn.com.pinai.center.bean.api.req.BoxNumberManagementUnbindReq;
import cn.com.pinai.center.bean.api.resp.BoxNumberManagementOutInfo;
import cn.com.pinai.center.bean.api.resp.WorkProcedureOutput;
import cn.com.pinai.center.bean.dataobject.BoxNumberManagementDO;
import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementQueryEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementUnbindEntity;
import cn.com.pinai.center.bean.entity.ProcessEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BoxNumberManagementConverter
        extends EntityDoConverter<BoxNumberManagementEntity, BoxNumberManagementDO>,
        EntityOutConverter<BoxNumberManagementEntity, BoxNumberManagementOutInfo> {

    BoxNumberManagementEntity addToEntity(BoxNumberManagementAddReq boxNumberManagementAddReq);

    BoxNumberManagementEntity editToEntity(BoxNumberManagementEditReq boxNumberManagementEditReq);

    BoxNumberManagementQueryEntity queryToEntity(BoxNumberManagementPageQueryReq boxNumberManagementPageQueryReq);

    WorkProcedureOutput processEntityToOuts(ProcessEntity item);

    BoxNumberManagementUnbindEntity unbindReqToEntity(BoxNumberManagementUnbindReq editReq);
}
