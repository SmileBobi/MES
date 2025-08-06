package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 物料工序报工表 服务类
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
public interface MaterialProduceReportService {
    void add(MaterialProduceReportEntity materialProduceReportEntity);

    void edit(MaterialProduceReportEntity materialProduceReportEntity);

    PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity
            pageQueryEntity);
    List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<MaterialProduceReportEntity> list(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    ReportEntity packageReport(PackageReportEntity packageReport);

    CancelReportEntity cancelReport(String reportId);

    ReportEntity weldReport(ProductWeldReportEntity  productWeldReport);

    PageResult<ResistanceReportOutput> detailsPageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity);

    PageResult<ResistanceReportOutput> detailsPageQuery(PageResult<MaterialProduceReportEntity> pageResult);

    List<ResistanceReportOutput> listQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<ResistanceReportOutput> reportEntitysToResistanceOuts(List<MaterialProduceReportEntity> data);

    PageResult<CCDReportOutInfo> CCDEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    Map<String,  List<Long>> productOutDetail(ProductOutPutDetailReq detail);

    List<ProduceNgYieldOutput>  produceNgYield(ProcessNgYieldQueryReq queryReq);

    List<ProcedureYieldOutInfo> procedureYieldQuery(ProcedureYieldQueryReq params);

    void ngReasonCheck(NgReasonCheckReq req);

    List<ProductionErrorCensusOutInfo> productionErrorCensus(ProductionErrorCensusEntity params);

    MaterialProduceReportEntity productionCodeQueryReport(String packageCode);

    Response laserReport(ProductLaserReportEntity laserReportEntity);

    InitLaserReportOutput initLaserReport(InitLaserReportEntity initLaserReportEntity);

    MaterialProduceReportEntity getFirstProductionByPackageCode(String packageCode);

    MaterialProduceReportEntity getOneByReportId(String reportId);

    void shardingTempData();

    int getCountOfTempData();

    List<MaterialProduceReportEntity> listDB(String materialProductionCode);

    List<MaterialProduceReportEntity> queryPackageCode(String materialProductionCode);

    Response inspectionReport(ProductInspectionReportEntity inspectionReportEntity);

    InitInspectionReportOutput initInspectionReport(InitInspectionReportEntity inspectionReportEntity);

    Response appearanceReport(ProductAppearanceReportEntity appearanceReportEntity);

    InitAppearanceReportOutput initAppearanceReport(InitAppearanceReportEntity appearanceReportEntity);

    PageResult<InspectionReportOutput> inspectionEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    PageResult<AppearanceReportOutput> appearanceEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    List<CCDReportOutInfo> reportListToCCDOutInfos(List<MaterialProduceReportEntity> pageResult);

    List<InspectionReportOutput> reportListToInspectionOutInfos(List<MaterialProduceReportEntity> pageResult);

    List<AppearanceReportOutput> reportListToAppearanceOutInfos(List<MaterialProduceReportEntity> pageResult);

    List<WeldReportOutInfo> reportListToWeldOutInfos(List<MaterialProduceReportEntity> entities);

    PageResult<WeldReportOutInfo> weldEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    List<MaterialProduceReportOutput> entitiesToOutList(List<MaterialProduceReportEntity> list);

    void setProductionDate(PageResult<MaterialProduceReportEntity> pageResult) throws ParseException;

    Response pressFitReport(PressFitReportEntity pressFitReportEntity);

    Response checkSolderPadReport(CheckReportDataEntity entity);

    Response solderPadReport(SoldPadInspectionReceiveDataEntity solderPadInspectionReportEntity);

    PageResult<CrackReportOutInfo> crackEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    List<CrackReportOutInfo> reportListToCrackOutInfos(List<MaterialProduceReportEntity> pageResult);

    PageResult<NTCReportOutInfo> NTCEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    List<NTCReportOutInfo> reportListToNTCOutInfos(List<MaterialProduceReportEntity> pageResult);

    PageResult<ChipReportOutInfo> ChipEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    List<ChipReportOutInfo> reportListToChipOutInfos(List<MaterialProduceReportEntity> pageResult);

    /**
     * 批量查询报工时间记录
     * @param queryList
     * @return
     */
    List<ReportDateOutInfo> getMaterialProduceReportByCode(List<String> queryList);

    /**
     * 3514焊接线----激光焊接报工
     * @param laserReportEntity
     * @return
     */
    Response tfofLaserReport(TfofLaserReportEntity laserReportEntity);

    Response weldBeforeReport(WeldBeforeReportEntity weldBeforeReportEntity);

    Response weldBeforeCheck(WeldBeforeReportEntity weldBeforeReportEntity);

    PageResult<SolderPadInspectionReportOutput> solderEntityToOutInfo(PageResult<MaterialProduceReportEntity> pageResult);

    PageResult<ScrapOrderOutInfo> pageEntityToScrapOrderOut(PageResult<MaterialProduceReportEntity> pageResult);

    List<ScrapOrderOutInfo> entitiesToScrapOrderOutInfos(List<MaterialProduceReportEntity> pageResult);

    List<ScrapOrderExportOutInfo> entitiesToScrapOrderExportOutInfos(List<MaterialProduceReportEntity> pageResult);
    /**
     * 根据序列号锁定ccd工站
     * @param materialProduceReportEntity
     */
    void editReportLockStatus(MaterialProduceReportEntity materialProduceReportEntity);

    String setUpErrorCode(MaterialErrorInfoReq materialErrorInfoReq);

    /**
     * 报工72小时校验
     * @param category
     * @param status
     * @return
     */
    Boolean editTimeSwitch(String category, String status);

    CustomSwitchEntity getTimeSwitch(String category);

    void addPackPicture(MaterialProduceReportAddReq req);

    void updateTimeByCode(MaterialProduceReportEntity entity1001);

    List<MaterialProduceReportDO> queryListByMaterialCodes(List<String> list);

    /**
     * 通过序列号解锁
     * @param materialProductionCode
     */
    void unLockReport(String materialProductionCode);

    List<TcoLotOutInfo> queryTcoLotList(String orderId);

    void updateTableBySql(String sql);

    int countBySql(String sql);

    /**
     * 包装报工校验
     * @param packageReportEntity
     * @return
     */
    boolean packageReportCheck(PackageReportEntity packageReportEntity);

    /**
     * 根据id和产品序列号删除报工
     * @param req
     * @return
     */
    boolean deleteReportType(MaterialProduceReportDeleteReq req);
}
