package cn.com.pinai.fm.converter;

import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutInfo;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlRecordsOutInfo;
import cn.com.pinai.fm.bean.api.req.FmImportExportPageQueryReq;
import cn.com.pinai.fm.bean.api.resp.FmImportExportOutInfo;
import cn.com.pinai.fm.bean.dataobject.FmImportExportDO;
import cn.com.pinai.fm.bean.entity.FirstSampleReportExportTitleEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportQueryEntity;
import cn.com.pinai.fm.bean.entity.ProcessConditionControlExportTitleEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface FmImportExportConverter
        extends EntityOutConverter<FmImportExportEntity, FmImportExportOutInfo>,
        EntityDoConverter<FmImportExportEntity, FmImportExportDO> {

    FmImportExportQueryEntity fmQueryReqToEntity(FmImportExportPageQueryReq fmImportExportPageQueryReq);

    @Mappings({
            @Mapping(target = "finalResult", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(info.getFinalResult()))")
    })
    FirstSampleReportExportTitleEntity outInfoToExportTitle(FirstSampleReportOutInfo info);

    @Mappings({
            @Mapping(target = "finalResultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(info.getFinalResult()))")
    })
    ProcessConditionControlExportTitleEntity infoToExportTitle(ProcessConditionControlRecordsOutInfo info);
}
