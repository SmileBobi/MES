package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface GaugeRepository {

    boolean del(String gaugeCode);

    boolean add(GaugeEntity gaugeEntity);

    boolean edit(GaugeEntity gaugeEntity);

    PageResult<GaugeEntity> pageQuery(GaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeEntity> list(GaugeQueryEntity gaugeQueryEntity);

    List<GaugeEntity> queryAll();

    List<GaugeEntity> queryNoScrapGauges();

    GaugeEntity getEntityByGaugeCode(String gaugeCode);


    /**
     * 更新单据状态 审核 未审核
     *
     * @param gaugeCode 计代码
     * @param status    状态
     * @return boolean
     */
    boolean updateStatus(String gaugeCode, Integer status);


    /**
     * 更新治具状态 保养 未保养
     *
     * @param gaugeCode   计代码
     * @param gaugeStatus 状态
     * @return boolean
     */
    boolean updateGaugeStatus(String gaugeCode, Integer gaugeStatus);

    void updateMaintenanceStartTimeAndGaugeStatus(String gaugeCode);

    boolean increUseNum(String abrasivesCode, int i);

    boolean reduceUseNum(String abrasivesCode,int i);

    List<GaugeEntity> listAvailable();

    List<GaugeEntity> getEntityByGaugeCodes(List<String> gaugeCodeList);

    void increaseGaugeUseTimes(List<String> codeList,List<Integer> timesList);

    GaugeEntity getEntityByGaugeName(String gaugeName);

    boolean addLifeUpperLimit(String gaugeCode, Long continueUseCount);

    boolean addGaugeUseCount(String gaugeCode, Integer useCount);

    List<GaugeEntity> getEntityByProAndMachine(String procedureCode,String machineCode);

    boolean updateBySheetCode(String sheetCode);

    boolean  updateSurplusUseCount(String gaugeCode);
}