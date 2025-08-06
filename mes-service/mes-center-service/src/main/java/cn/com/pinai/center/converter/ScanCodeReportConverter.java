package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ScanCodeReportPackageCodeReq;
import cn.com.pinai.center.bean.api.req.ScanCodeReportPageQueryReq;
import cn.com.pinai.center.bean.api.req.ScanCodeReportReq;
import cn.com.pinai.center.bean.api.resp.ScanCodeReportOutput;
import cn.com.pinai.center.bean.dataobject.ScanCodeReportDO;
import cn.com.pinai.center.bean.entity.ScanCodeReportEntity;
import cn.com.pinai.center.bean.entity.ScanCodeReportPackageCodeEntity;
import cn.com.pinai.center.bean.entity.ScanCodeReportQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ScanCodeReportConverter extends EntityDoConverter<ScanCodeReportEntity, ScanCodeReportDO>,
        EntityOutConverter<ScanCodeReportEntity, ScanCodeReportOutput> {

    ScanCodeReportEntity scanCodeReportReqToScanCodeReportEntity(ScanCodeReportReq scanCodeReportReq);

    ScanCodeReportQueryEntity scanCodeReportDOQueryToEntity(ScanCodeReportPageQueryReq scanCodeReportPageQueryReq);

    ScanCodeReportPackageCodeEntity ScanCodeReportPackageToEntity(ScanCodeReportPackageCodeReq scanCodeReportPackageCodeReq);

//    @Mappings({
//            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
//                    "(reportEntity.getUnbindSign()))")
//    })
    ScanCodeReportOutput entityToOutput(ScanCodeReportEntity reportEntity);
}
