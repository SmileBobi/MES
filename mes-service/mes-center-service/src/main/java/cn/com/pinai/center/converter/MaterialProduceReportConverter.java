package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MaterialProduceReportConverter extends EntityDoConverter<MaterialProduceReportEntity, MaterialProduceReportDO>,
        EntityOutConverter<MaterialProduceReportEntity, MaterialProduceReportOutput> {

    MaterialProduceReportEntity materialProduceReportDOAddToEntity(MaterialProduceReportAddReq materialProduceReportAddReq);

    MaterialProduceReportEntity materialProduceReportDOEditToEntity(MaterialProduceReportEditReq materialProduceReportEditReq);

    MaterialProduceReportQueryEntity materialProduceReportDOQueryToEntity(MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq);

    PackageReportEntity packageReportReqToEntity(PackageReportReq packageReportReq);

    ProductWeldReportEntity weldReportReqToProductWeldReportEntity(WeldReportReq weldReportReq);

    @Mappings({
            @Mapping(source = "materialProductionCode", target = "materialProductCode")
    })
    MaterialProductEntity weldReportReqToMaterialProductEntity(ProductWeldReportEntity reportEntity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "materialProductionCodeAuxiliary", source = "sequenceAuxiliary"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    ResistanceReportEntity resistanceDataEnityToReportEntity(ResistanceReceiveDataEntity entity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    CCDReportEntity CCDDataEnityToReportEntity(CCDReceiveDataEntity entity);

    CCDReceiveDataEntity CCDReqToCCDEntity(CCDReceiveDataReq data);

    ChipReceiveDataEntity ChipReqToChipEntity(ChipReceiveDataReq data);

    @Mappings({
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(materialProduceReportEntity.getUnbindSign()))")
    })
    ResistanceReportOutput dataEntityToOut(MaterialProduceReportEntity materialProduceReportEntity);

    @Mappings({
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(materialProduceReportEntity.getUnbindSign()))"),
            @Mapping(target = "repaintSignDesc", expression = "java(cn.com.pinai.center.constant.RepaintSignEnum.getDescByCode" +
                    "(materialProduceReportEntity.getRepaintSign()))")
    })
    PackageReportOutInfo packageDataEntityToOut(MaterialProduceReportEntity materialProduceReportEntity);

    CensusDataEntity censusReqToEntity(CensusDataReq data);
    @Mappings({
        @Mapping(target = "startTime", expression = "java(cn.com.pinai.core.helper.DateHelper.asLocalDateTime(entity.getStartTime()))"),
    })
    ReportCensusQueryEntity dataEntityToQueryEntity(CensusDataEntity entity);

    ReportCensusOutput censusEntityToOutPut(ReportCensusEntity reportCensus);

    CheckReportDataEntity checkReqToEntity(CCDCheckReportDataReq data);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    CCDReportEntity ReportDataEnityToCCDReportEntity(CheckReportDataEntity entity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    ChipReportEntity ReportDataEnityToChipReportEntity(CheckReportDataEntity entity);

    List<ProductionErrorCensusOutInfo> errorEntitysToOutInfos(List<ErrorCensusEntity> errorCensus);

    ProductLaserReportEntity laserReportReqToProductLaserReportEntity(LaserReportReq laserReportReq);

    @Mappings({
            @Mapping(source = "materialProductionCode", target = "materialProductCode")
    })
    MaterialProductEntity laserReportEntityToMaterialProductEntity(ProductLaserReportEntity baseMaterialProduceReportEntity);

    InitLaserReportEntity initLaserReportReqToEntity(InitLaserReportReq initLaserReportReq);

    InitLaserReportOutput productionOrderDetailEntityToOutput(ProductionOrderDetailEntity reportWorkingProcedureDetail);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(target = "operationType", expression = "java(Integer.parseInt(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType()))"),
            @Mapping(source = "userId", target = "createUser")
    })
    CCDReceiveDataEntity CCDImportDataToCCDEntity(ExcelImportCCDReport data);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(target = "operationType", expression = "java(Integer.parseInt(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType()))"),
            @Mapping(source = "userId", target = "createUser")
    })
    ChipReceiveDataEntity ChipImportDataToChipEntity(ExcelImportChipReport data);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode().toString())"),
            @Mapping(source = "userId", target = "createUser")
    })
    ResistanceReceiveDataEntity ResistanceImportDataToEntity(ExcelImportResistanceReport data);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    ProductWeldReportEntity weldImportDataToEntity(ExcelImportWeldReport data);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    ProductLaserReportEntity laserReportImportToEntity(ExcelImportLaserReport data);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    PackageReportEntity packageImportDataToEntity(ExcelImportPackageReport data);

    PackageRecordsGenerateEntity packageRecordsGenerateReqToEntity(PackageRecordsGenerateReq packageRecordsGenerateReq);

    MaterialProduceReportQueryEntity censusEntityToQueryEntity(ReportCensusQueryEntity entity);

    ProductInspectionReportEntity inspectionReportReqToEntity(InspectionReportReq inspectionReportReq);

    InitInspectionReportEntity initInspectionReportReqToEntity(InitInspectionReportReq initInspectionReportReq);

    InitInspectionReportOutput productionOrderDetailEntityToInspectionOutput(ProductionOrderDetailEntity productionOrderDetail);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResultDescr()).getCode())"),
            @Mapping(target = "operationType", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType())"),
            @Mapping(source = "userId", target = "createUser")
    })
    ProductInspectionReportEntity inspectionReportImportToEntity(ExcelImportInspectionReport data);

    ProductAppearanceReportEntity appearanceReportReqToEntity(AppearanceReportReq appearanceReportReq);

    InitAppearanceReportEntity initAppearanceReportReqToEntity(InitAppearanceReportReq appearanceReportReq);

    InitAppearanceReportOutput productionOrderDetailEntityToAppearanceOutput(ProductionOrderDetailEntity productionOrderDetail);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResultDescr()).getCode())"),
            @Mapping(target = "operationType", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType())"),
            @Mapping(source = "userId", target = "createUser")
    })
    ProductAppearanceReportEntity appearanceReportImportToEntity(ExcelImportAppearanceReport data);

    TcoLotEntity weldReportReqToTcoLotEntity(WeldReportReq weldReportReq);

    TcoLotEntity importDataToTcoLotEntity(ExcelImportWeldReport data);

    PressFitReportEntity pressReportImportToEntity(ExcelImportPressFitReport data);

    SolderPadInspectionReportEntity solderPadReportImportToEntity(ExcelImportSolderPadInspectionReport data);

    PressFitReportEntity pressReportReqToEntity(PressFitReportReq data);

    SoldPadInspectionReceiveDataEntity solderPadReportReqToEntity(SolderPadInspectionReportReq data);

    CrackReceiveDataEntity crackReqToCCDEntity(CrackReceiveDataReq data);

    CrackDetectionReceiveDataEntity crackDetectionReqToCCDEntity(CrackDetectionReceiveDataReq data);

    TfofCCDReportEntity CCDAutomationReceiveDataReqToCCDEntity(CCDAutomationReceiveDataReq data);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    CrackReportEntity crackDataEnityToReportEntity(CrackReceiveDataEntity entity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    CrackDetectionReportEntity crackDetectionDataEnityToReportEntity(CrackDetectionReceiveDataEntity entity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    CrackDetectionReportEntity ReportDataEnityToCrackDetectionReportEntity(CheckReportDataEntity entity);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    CrackReportEntity ReportDataEnityToCrackReportEntity(CheckReportDataEntity entity);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(target = "operationType", expression = "java(Integer.parseInt(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType()))"),
            @Mapping(source = "userId", target = "createUser")
    })
    CrackReceiveDataEntity crackImportDataToEntity(ExcelImportCrackReport data);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    NTCReportEntity NTCDataEnityToReportEntity(NTCReceiveDataEntity entity);

    NTCReceiveDataEntity NTCReqToNTCEntity(NTCReceiveDataReq data);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    NTCReportEntity ReportDataEnityToNTCReportEntity(CheckReportDataEntity entity);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(target = "operationType", expression = "java(Integer.parseInt(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType()))"),
            @Mapping(source = "userId", target = "createUser")
    })
    NTCReceiveDataEntity NTCImportDataToNTCEntity(ExcelImportNTCReport data);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(target = "operationType", expression = "java(Integer.parseInt(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType()))"),
            @Mapping(source = "userId", target = "createUser")
    })
    CrackDetectionReceiveDataEntity crackDetectionImportDataToEntity(ExcelImportCrackReport data);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    ChipReportEntity ChipDataEnityToReportEntity(ChipReceiveDataEntity entity);

    TfofLaserReportEntity tfofLaserReportReqToProductLaserReportEntity(TfofLaserReportReq laserReportReq);

    WeldBeforeReportEntity weldBeforeReqToEntity(WeldBeforeReportReq weldBeforeReportReq);

    @Mappings({
            @Mapping(target = "equipmentId", source = "equipment"),
            @Mapping(target = "materialProductionCode", source = "sequence"),
            @Mapping(target = "operationTime", source = "operationTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    SolderPadInspectionReportEntity crackSoldPadInspectionDataToReportEntity(SoldPadInspectionReceiveDataEntity entity);

    @Mappings({
            @Mapping(target = "result", expression = "java(cn.com.pinai.user.enums.OkNgEnum.getEnumByDescr(data.getResult()).getCode())"),
            @Mapping(target = "operationType", expression = "java(Integer.parseInt(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByDesc(data.getOperationType()).getType()))"),
            @Mapping(source = "userId", target = "createUser")
    })
    SoldPadInspectionReceiveDataEntity solderPadImportDataToEntity(ExcelImportSolderPadInspectionReport data);

    MaterialProduceReportQueryEntity scrapOrderQueryToEntity(ScrapOrderPageQueryReq scrapOrderPageQueryReq);

    ScrapOrderOutInfo dataEntityToScrapOrderOut(MaterialProduceReportEntity reportEntity);

    ScrapOrderExportOutInfo dataEntityToScrapOrderExportOut(MaterialProduceReportEntity reportEntity);
}
