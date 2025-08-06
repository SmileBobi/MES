package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.MaterialErrorInfoReq;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportAddReq;
import cn.com.pinai.center.bean.api.resp.ProductionErrorCensusOutInfo;
import cn.com.pinai.center.bean.api.resp.ReportDateOutInfo;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * <p>
 * 物料工序报工表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
public interface MaterialProduceReportRepository {

    boolean add(MaterialProduceReportEntity materialProduceReportEntity);

    boolean edit(MaterialProduceReportEntity materialProduceReportEntity);

    boolean editDataB(MaterialProduceReportEntity materialProduceReportEntity);

    PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialProduceReportEntity> list(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    List<MaterialProduceReportEntity> listByMaterialProductionCode(String materialProductionCode);

    List<MaterialProduceReportEntity> queryPackageCode(String materialProductionCode);

    List<MaterialProduceReportEntity> listByMaterialProductionCodeWithoutNewRecord(String materialProductionCode);

    List<MaterialProduceReportEntity> getAllCCDRecordByProductionCode(String productionCode);

    List<MaterialProduceReportEntity> getAllChipRecordByProductionCode(String productionCode);

    List<MaterialProduceReportEntity> getAllResistanceRecordByProductionCode(String productionCode);

    MaterialProduceReportEntity getOneByReportId(String reportId);

    boolean delete(String reportId);

    boolean deleteByMaterialProductionCode(String reportId, String materialProductionCode);

    boolean updateRepaintSign(String reportId, String materialProductionCode);

    boolean deleteByReportId(String reportId);

    /**
     * 更新焊接模具信息
     *
     * @param reportId      报告id
     * @param abrasivesCode 磨料磨具的代码
     * @return boolean
     */
    boolean updateWeldMouldInfo(String reportId, String materialProductionCode, String abrasivesCode);

    /**
     * 获取该时间之后的统计数据
     *
     * @param entity
     * @return
     */
    ReportCensusEntity getReportCensus(ReportCensusQueryEntity entity);

    /**
     * 获取指定时间内数据
     *
     * @param entity
     * @param result
     * @return
     */
    List<MaterialProduceReportEntity> getReportData(ReportCensusQueryEntity entity, boolean result);

    /**
     * 修改最新记录标记
     *
     * @param reportId
     * @return
     */
    boolean updateRecordSign(String reportId);

    /**
     * 获取该时间区间设备的良品率
     *
     * @param cqReqToRCQueryEntity
     * @return
     */
    Double excellentRateCensus(ReportCensusQueryEntity cqReqToRCQueryEntity);

    Long getProductOutDetailStat(ProductOutDetailQueryEntity entity);

    Long produceNgYield(ProduceNgYieldQueryEntity entity);

    ProcedureYieldEntity getProcedureYield(ProcedureYieldQueryEntity entity);

    List<ProductionErrorCensusOutInfo> productionErrorCensus(ProductionErrorCensusEntity params);

    MaterialProduceReportEntity productionCodeQueryReport(String productionCode);

    Boolean updatePackageReportPackageCode(String materialProductionCode, String newPackageCode, String oldPackageCode);

    void shardingTempData(int i, CountDownLatch latch, int pageNum, int size);

    void truncateTempData();

    List<MaterialProduceReportEntity> listByConditions(String abrasivesCode, String productionCode, String productionLine, String equipmentName);

    MaterialProduceReportEntity getOneByConditions(String materialProductionCode, String packageCode);

    MaterialProduceReportEntity getWeldReport(String materialProductionCode);

    MaterialProduceReportEntity getFirstProductionByPackageCode(String packageCode);

    List<MaterialProduceReportEntity> listByReportType(String reportType, Date startTime, Date endTime);

    MaterialProduceReportEntity getOneByProductionCodeAndReportType(String materialProductionCode, String reportType, String gaugeCode);

    MaterialProduceReportEntity getByProductionCodeAndReportType(String materialProductionCode, String reportType);

    MaterialProduceReportEntity getOneByProductionCodeAndReportTypeAndEquipmentId(String materialProductionCode, String reportType, String equipmentId);

    Boolean updateProductionCode(String newProductionCode, String oldProductionCode);

    List<MaterialProduceReportEntity> getAllInspectionRecordByProductionCode(String productionCode);

    List<MaterialProduceReportEntity> getAllAppearanceRecordByProductionCode(String productionCode);

    List<MaterialProduceReportEntity> getAllPressFitRecordByProductionCode(String productionCode);

    boolean updateWeldTcoLot(String reportId, String materialProductionCode, String tcoLot);

    List<MaterialProduceReportEntity> listByMaterialPackageCode(String boxNumber);

    /**
     * 修改解绑标记
     *
     * @param materialProductionCode
     * @param reportType
     * @return
     */
    boolean updateUnbindSign(String materialProductionCode, String reportType);

    MaterialProduceReportEntity getFirstProductionByWorkProcedure(String workProcessCode);

    List<MaterialProduceReportEntity> getAllRecordByProductionCodeListAndReportType(List<String> productionCodes, String reportType);

    List<MaterialProduceReportEntity> getAllCrackRecordByProductionCode(String materialProductionCode);

    List<MaterialProduceReportEntity> getAllFirstJudgmentCrackRecordByProductionCode(String materialProductionCode);

    List<MaterialProduceReportEntity> getAllEquipmentRepeatCrackRecordByProductionCode(String materialProductionCode);

    List<MaterialProduceReportEntity> getAllFirstJudgmentSolderRecordByProductionCode(String materialProductionCode);

    List<MaterialProduceReportEntity> getAllNTCRecordByProductionCode(String materialProductionCode);

    boolean updateCrackMaterial(String reportType, String materialProductionCode, String operationType, Integer result);

    /**
     * 获取CCD最新一条报工记录
     * @param materialProductionCode
     * @return
     */
    MaterialProduceReportEntity getLatestCCDRecord(String materialProductionCode);

    /**
     * 更新CCD最新一条报工记录的extraInfo、result、error_code字段
     * @param entity
     */
    boolean updateCCDPoint(MaterialProduceReportEntity entity);

    /**
     * 更新副序列号
     * @param reportId
     * @param materialProductionCodeAuxiliary
     */
    boolean updateMaterialProductionCodeAuxiliary(String reportId, String materialProductionCodeAuxiliary);

    /**
     * 查询已删除的电测数据
     * @param productionCode
     * @return
     */
    List<MaterialProduceReportEntity> getDeletedResistanceRecordByProductionCode(String productionCode);

    /**
     * 根据序列号批量查询报工时间信息
     * @param queryList
     * @return
     */
    List<ReportDateOutInfo> getMaterialProduceReportByCode(List<String> queryList);

    /**
     * 根据序列号锁定CCD工站
     * @param materialProduceReportEntity
     */
    void editReportLockStatus(MaterialProduceReportEntity materialProduceReportEntity);

    String setUpErrorCode(MaterialErrorInfoReq materialErrorInfoReq);
    /**
     * 获取焊接工站报工结果
     * @param productionCode
     * @return
     */
    MaterialProduceReportEntity getWeldReportByMaterialProductionCode(String productionCode);

    void addPackPicture(MaterialProduceReportAddReq req);

    /**
     * 修改焊盘检测时间
     * @param materialProductionCode
     */
    void updatePadCheckTime(String materialProductionCode);

    void updateTimeByCode(MaterialProduceReportEntity entity1001);

    /**
     * 修改工站报工结果
     * @param materialProductionCode
     * @param type
     * @param code
     */
    boolean editProcedureResult(String materialProductionCode, String type, Integer code);

    /**
     * 获取开裂检测工站最新报工记录
     * @param materialProductionCode
     * @return
     */
    MaterialProduceReportEntity getCrackNewRecordByMaterialProductionCode(String materialProductionCode);

    /**
     * 修改开裂检测报工信息NG
     * @param materialProductCode
     * @param imageInfo
     */
    boolean editCrackReportInfoNG(String materialProductCode,Long id, String imageInfo);

    boolean updateUnbindSignBatch(String materialProductCode, List<String> reportTypeList);

    List<MaterialProduceReportDO> queryListByMaterialCodes(List<String> list);

    void unLockReport(String materialProductionCode);

    void updateTableBySql(String sql);

    int countBySql(String sql);

    boolean deleteByMaterialProductionCodeAndReportType(String reportType, String materialProductionCode);
}