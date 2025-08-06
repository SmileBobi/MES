package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author junhe
 * @since 2022-03-12 11:35:07
 */
public interface GaugeUpkeepWarningRepository {


    boolean add(GaugeUpkeepWarningEntity gaugeUpkeepWarningEntity);

    List<GaugeUpkeepWarningEntity> list(GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity);

    PageResult<GaugeUpkeepWarningEntity> pageQuery(GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity, PageQueryEntity pageQueryEntity);

    long count();

    void updateStatus(String gaugeCode,Integer status);

    void updateCurrentThreshold(String gaugeCode, Integer currentThreshold);


}