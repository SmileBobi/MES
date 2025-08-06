package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.TcoGaugePageQueryReq;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface TcoGaugeService {

    boolean delete(String gaugeCode);

    void add(TcoGaugeEntity gaugeEntity);

    void edit(TcoGaugeEntity gaugeEntity);

    PageResult<TcoGaugeEntity> pageQuery(TcoGaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoGaugeEntity> listQuery(TcoGaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity);

    /**
     * 添加治具维护
     *
     * @param gaugeCode 计代码
     * @return boolean
     */
    void addGaugeUpkeep(String gaugeCode);

    void endGaugeUpkeep(String gaugeCoed);

    TcoGaugeEntity checkEntityExist(String identifyingId);

    List<TcoGaugeEntity> listAvailableGauge();

    List<TcoGaugeEntity> getEntityByGaugeCodes(List<String> codeList);

    void increaseGaugeUseTimes(List<String> codeList,List<Integer> timesList);
}
