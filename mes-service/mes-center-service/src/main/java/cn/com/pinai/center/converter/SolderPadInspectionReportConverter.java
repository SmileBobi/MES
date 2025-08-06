package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.SolderPadInspectionReportOutput;
import cn.com.pinai.center.bean.entity.CheckReportDataEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.SolderPadInspectionReportEntity;
import cn.com.pinai.center.bean.entity.SolderPadReportOutEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface SolderPadInspectionReportConverter extends EntityOutConverter<MaterialProduceReportEntity, SolderPadInspectionReportOutput> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode(reportEntity.getResult()))" ),
            @Mapping(target = "operationTypeDesc", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByType(reportEntity.getOperationType()).getDesc())" ),
            @Mapping(target = "reportLockDesc", expression = "java(cn.com.pinai.center.enums.ReportLockStateEnum.getEnumByState(reportEntity.getReportLock()).getDesc())" ),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(reportEntity.getUnbindSign()))")
    })
    SolderPadInspectionReportOutput entityToOut(MaterialProduceReportEntity reportEntity);

    PageResult<SolderPadReportOutEntity> pageEntityToPageOutEntity(PageResult<MaterialProduceReportEntity> pageResult);

    @Mappings({
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(reportEntity.getUnbindSign()))")
    })
    SolderPadInspectionReportOutput dataEntityToOut(SolderPadReportOutEntity reportEntity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    SolderPadInspectionReportEntity reportDataEntityToReportEntity(CheckReportDataEntity entity);
}
