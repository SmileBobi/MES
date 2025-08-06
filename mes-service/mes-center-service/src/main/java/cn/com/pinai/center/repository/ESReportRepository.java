package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.req.YieldTrendQueryReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 日志表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
public interface ESReportRepository {

    PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity uacLogQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean limitNum, Boolean isNewRecord, Boolean isUnbindSign);

    List<MaterialProduceReportEntity> queryListByPackageCode(String packageCode, Boolean limitNum, Boolean isNewRecord, Boolean isUnbindSign);

    List<MaterialProduceReportEntity> queryResList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean limitNum, Boolean isNewRecord, Boolean isUnbindSign);
    List<MaterialProduceReportEntity> queryExportList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, int pageIndex, int pageSize);

    MaterialProduceReportEntity getOne(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    MaterialProduceReportEntity getOldOne(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    Long selectCount(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    Long selectReportCount(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    Long selectResCount(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    ReportCensusEntity getReportCensus(ReportCensusQueryEntity entity);

    List<MaterialProduceReportEntity> getReportData(ReportCensusQueryEntity entity, boolean result);

    List<ErrorCensusEntity> getErrorCensus(ProductionErrorCensusEntity params);

    List<MaterialProduceReportEntity> getMaterialDate(String boxNumber);

    MaterialProduceReportEntity getOneBySort(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, String update_time, String asc);

    Long selectCountByMachIneTypeId(DownTimeReq downTimeReq);

    List<MaterialProduceReportEntity> selectListByMachIneTypeId(DownTimeReq downTimeReq);

    List<MaterialProduceReportEntity> selectNgCountByMachIneTypeId(DownTimeReq downTimeReq);

    /**
     * 根据产品序列号、报工类型、自定义字段和自定义字段值来查询list
     *
     * @param entityList 产品序列号list
     * @param reportType 报工类型
     * @param fieldName  自定义字段
     * @param fieldValue 自定义字段值
     * @return
     */
    List<MaterialProduceReportEntity> getListByProductionCodeAndReportType(List<String> entityList, String reportType, String fieldName, String fieldValue);

    List<MaterialProduceReportEntity> getListByProcedureCode(String procedureCode);

    List<MaterialProduceReportEntity> getListByProcedureCodes(List<String> workProcedures,MaterialProduceReportQueryEntity materialProduceReportQueryEntity,Boolean isNewRecord);

    List<MaterialProduceReportEntity> queryPageList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, int pageIndex, int pageSize, Boolean isNewRecord);

    /**
     * 获取已删除的数据
     *
     * @param materialProduceReportQueryEntity
     * @param isNewRecord
     * @param isUnbindSign
     * @param isDeleted
     * @return
     */
    List<MaterialProduceReportEntity> listDeleted(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean isNewRecord, Boolean isUnbindSign, Boolean isDeleted);

    /**
     * 根据序列号批量查询报工信息
     * @param reportDataList
     * @param reportType
     * @return
     */
    List<MaterialProduceReportEntity> queryListByCode(List<ReportDataEntity> reportDataList, String reportType);

    List<YieldTrendEntity> getYieldTrend(YieldTrendQueryReq yieldTrendQueryReq);

    /**
     * 根据箱号批量查询序列号报工信息
     * @param packageCodes
     * @return
     */
    List<MaterialProduceReportEntity> queryListByPackageCodes(List<PackageCodeDataEntity> packageCodes);
}