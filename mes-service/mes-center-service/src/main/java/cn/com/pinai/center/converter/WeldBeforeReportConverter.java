package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.WeldBeforeReportAddReq;
import cn.com.pinai.center.bean.api.req.WeldBeforeReportEditReq;
import cn.com.pinai.center.bean.api.req.WeldBeforeReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.WeldBeforeReportOutput;
import cn.com.pinai.center.bean.dataobject.WeldBeforeReportDO;
import cn.com.pinai.center.bean.entity.ProductionCodeDetailEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportEntity;
import cn.com.pinai.center.bean.entity.WeldBeforeReportQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WeldBeforeReportConverter extends EntityDoConverter<WeldBeforeReportEntity, WeldBeforeReportDO>,
        EntityOutConverter<WeldBeforeReportEntity, WeldBeforeReportOutput> {

    WeldBeforeReportEntity weldBeforeReportDOAddToEntity(WeldBeforeReportAddReq weldBeforeReportAddReq);

    WeldBeforeReportEntity weldBeforeReportDOEditToEntity(WeldBeforeReportEditReq weldBeforeReportEditReq);

    WeldBeforeReportQueryEntity weldBeforeReportDOQueryToEntity(WeldBeforeReportPageQueryReq weldBeforeReportPageQueryReq);

    ProductionCodeDetailEntity entityToDetailEntity(WeldBeforeReportEntity weldBeforeReportEntity);
}