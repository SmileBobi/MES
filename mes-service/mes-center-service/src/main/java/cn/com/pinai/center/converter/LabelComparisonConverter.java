package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CustomAddReq;
import cn.com.pinai.center.bean.api.req.CustomEditReq;
import cn.com.pinai.center.bean.api.req.CustomPageQueryReq;
import cn.com.pinai.center.bean.api.req.LabelComparisonPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.api.resp.LabelComparisonOutInfo;
import cn.com.pinai.center.bean.dataobject.CustomDO;
import cn.com.pinai.center.bean.dataobject.LabelComparisonDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportCustom;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface LabelComparisonConverter
        extends EntityDoConverter<LabelComparisonEntity, LabelComparisonDO>,
        EntityOutConverter<LabelComparisonEntity, LabelComparisonOutInfo> {

    LabelComparisonQueryEntity LabelComparisonQueryToEntity(LabelComparisonPageQueryReq LabelComparisonPageQueryReq);

}
