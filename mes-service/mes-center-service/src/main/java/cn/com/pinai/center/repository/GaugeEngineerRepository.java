package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeAcceptEntity;
import cn.com.pinai.center.bean.entity.GaugeAcceptQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
public interface GaugeEngineerRepository {

    List<GaugeEngineerEntity>  getGaugeEngineerByGaugeCode(String gaugeCode);

    List<GaugeEngineerEntity>  getLastGaugeEngineerByGaugeCode(String gaugeCode);

    PageResult<GaugeEngineerEntity> pageQuery(GaugeEngineerQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity);

}