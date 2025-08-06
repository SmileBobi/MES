package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.CCDReportOutInfo;
import cn.com.pinai.center.bean.entity.CCDReportOutEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CCDReportConverter extends EntityOutConverter<MaterialProduceReportEntity, CCDReportOutInfo> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))")
    })
    CCDReportOutInfo entityToOut(MaterialProduceReportEntity materialProduceReportEntity);

    PageResult<CCDReportOutEntity> pageEntityToPageOutEntity(PageResult<MaterialProduceReportEntity> pageResult);

    @Mappings({
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(reportEntity.getUnbindSign()))")
    })
    CCDReportOutInfo dataEntityToOut(CCDReportOutEntity reportEntity);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode(reportEntity.getResult()))" ),
            @Mapping(target = "operationTypeDesc", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByType(reportEntity.getOperationType()).getDesc())" ),
            @Mapping(target = "reportLockDesc", expression = "java(cn.com.pinai.center.enums.ReportLockStateEnum.getEnumByState(reportEntity.getReportLock()).getDesc())" ),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(reportEntity.getUnbindSign()))")
    })
    CCDReportOutInfo reportEntityToOutInfo(MaterialProduceReportEntity reportEntity);
}
