package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CodeRepaintDeleteReq;
import cn.com.pinai.center.bean.entity.CodeRepaintDelEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintQueryEntity;
import cn.com.pinai.center.bean.api.resp.CodeRepaintOutInfo;
import cn.com.pinai.center.bean.api.req.CodeRepaintAddReq;
import cn.com.pinai.center.bean.api.req.CodeRepaintEditReq;
import cn.com.pinai.center.bean.dataobject.CodeRepaintDO;
import cn.com.pinai.center.bean.api.req.CodeRepaintPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CodeRepaintConverter extends EntityDoConverter<CodeRepaintEntity, CodeRepaintDO>,
        EntityOutConverter<CodeRepaintEntity, CodeRepaintOutInfo> {

    CodeRepaintEntity codeRepaintDOAddToEntity(CodeRepaintAddReq codeRepaintAddReq);

    CodeRepaintEntity codeRepaintDOEditToEntity(CodeRepaintEditReq codeRepaintEditReq);

    CodeRepaintQueryEntity codeRepaintDOQueryToEntity(CodeRepaintPageQueryReq codeRepaintPageQueryReq);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    CodeRepaintEntity excelImportDataToEntity(ExcelImportCodeRepaint excelImportCodeRepaint);

    CodeRepaintEntity codeRepaintDODeleteToEntity(CodeRepaintDeleteReq codeRepaintDeleteReq);

    CodeRepaintDelEntity codeRepaintDelReqToEntity(CodeRepaintDeleteReq codeRepaintDeleteReq);
}