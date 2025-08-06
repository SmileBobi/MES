package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeQueryEntity;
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
public interface TcoGaugeRepository {

    boolean del(String gaugeCode);

    boolean add(TcoGaugeEntity gaugeEntity);

    boolean edit(TcoGaugeEntity gaugeEntity);

    PageResult<TcoGaugeEntity> pageQuery(TcoGaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoGaugeEntity> list(TcoGaugeQueryEntity gaugeQueryEntity);

    TcoGaugeEntity getEntityByGaugeCode(String gaugeCode);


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

    boolean increUseNum(String abrasivesCode, int i);

    boolean reduceUseNum(String abrasivesCode,int i);

    List<TcoGaugeEntity> listAvailable();

    List<TcoGaugeEntity> getEntityByGaugeCodes(List<String> gaugeCodeList);

    void increaseGaugeUseTimes(List<String> codeList,List<Integer> timesList);
}