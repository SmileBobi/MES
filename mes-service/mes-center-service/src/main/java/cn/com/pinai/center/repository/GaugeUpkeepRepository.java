package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
public interface GaugeUpkeepRepository {

    boolean add(GaugeUpkeepEntity gaugeUpkeepEntity);

    boolean edit(GaugeUpkeepEntity gaugeUpkeepEntity);

    PageResult<GaugeUpkeepEntity> pageQuery(GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeUpkeepEntity> list(GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity);

    List<GaugeUpkeepEntity> listByGaugeCode(String gaugeCode);

    boolean endGaugeUpkeep(Integer upkeepId);

    boolean endGaugeUpkeepNew(Integer upkeepId,String upkeepContent);
}