package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 冶具良率预警 数据操作层
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
public interface GaugeYieldWarningRepository {

    boolean add(GaugeYieldWarningEntity gaugeYieldWarningEntity);

    PageResult<GaugeYieldWarningEntity> pageQuery(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity, PageQueryEntity pageQueryEntity);

    Long count(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity);

    List<GaugeYieldWarningEntity> list(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity);

    GaugeYieldWarningEntity getLast(String GaugeId);
}