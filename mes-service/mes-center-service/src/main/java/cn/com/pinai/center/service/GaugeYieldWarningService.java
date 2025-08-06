package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 冶具良率预警 服务类
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
public interface GaugeYieldWarningService {
    void add(GaugeYieldWarningEntity entity);

    GaugeYieldWarningEntity getLast(String gaugeCode);

    PageResult<GaugeYieldWarningEntity> pageQuery(GaugeYieldWarningQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    Long getWarningTotal(GaugeYieldWarningQueryEntity queryEntity);

    List<GaugeYieldWarningEntity> list(GaugeYieldWarningQueryEntity queryEntity);
}
