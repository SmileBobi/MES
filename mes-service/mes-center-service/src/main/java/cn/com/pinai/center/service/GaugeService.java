package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.GaugeMaintenanceConfirmReq;
import cn.com.pinai.center.bean.api.resp.GaugeUseOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface GaugeService {

    boolean delete(String gaugeCode);

    void add(GaugeEntity gaugeEntity);

    void edit(GaugeEntity gaugeEntity);

    PageResult<GaugeEntity> pageQuery(GaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeEntity> listQuery(GaugeQueryEntity gaugeQueryEntity);

    /**
     * 添加治具维护
     *
     * @param gaugeCode 计代码
     * @return boolean
     */
    void addGaugeUpkeep(String gaugeCode);

    void endGaugeUpkeep(String gaugeCoed);

    void endGaugeUpkeepNew(String gaugeCoed,List<Integer> upkeepItems);

    GaugeEntity checkEntityExist(String identifyingId);

    List<GaugeEntity> listAvailableGauge();

    List<GaugeEntity> listNoReportGauge(String category);

    List<GaugeEntity> getEntityByGaugeCodes(List<String> codeList);

    void increaseGaugeUseTimes(List<String> codeList, List<Integer> timesList);

    Response<GaugeUseOutput> gaugeUseCheck(String gaugeCode);

    Response<GaugeEntity> getGaugeDetails(String gaugeCode);


    /**
     * 添加维修记录
     *
     * @param gaugeCode
     */
    void addGaugeMaintenance(String gaugeCode);

    /**
     * 治具报废
     *
     * @param gaugeCode
     */
    void addGaugeScrap(String gaugeCode);

    /**
     * 治具续用
     *
     * @param gaugeCode
     */
    void addGaugeContinuedUse(String gaugeCode, Long continueUseCount);

    GaugeBatchHandleEntity batchHandleUseCount(GaugeBatchEntity batchEntity);

    GaugeBatchHandleEntity batchHandleUseCountNew(GaugeBatchEntity batchEntity);

    /**
     * 结束维修
     * @param gaugeMaintenanceRecordEntity
     * @param contentIds
     * @param fileDetailsEntity
     */
    void endGaugeMaintenance(GaugeMaintenanceRecordEntity gaugeMaintenanceRecordEntity, List<Integer> contentIds, GaugeFileDetailsEntity fileDetailsEntity);

    /**
     * 维修确认
     * @param gaugeMaintenanceConfirmReq
     */
    void maintenanceConfirm(GaugeMaintenanceConfirmReq gaugeMaintenanceConfirmReq);

    /**
     * 获取履历表
     * @param gaugeCode
     */
    GaugeResumeEntity getResumeByGaugeCode(String gaugeCode);

    List<ProductionCodeDetailEntity> getProductionCodesByGaugeCode(String gaugeCode);

    List<ProductionCodeCheckDetailEntity> checkReportPointPosition(String gaugeCode);
}
