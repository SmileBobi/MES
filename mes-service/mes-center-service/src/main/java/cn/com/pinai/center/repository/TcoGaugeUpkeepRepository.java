package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepQueryEntity;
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
public interface TcoGaugeUpkeepRepository {

    boolean add(TcoGaugeUpkeepEntity gaugeUpkeepEntity);

    boolean edit(TcoGaugeUpkeepEntity gaugeUpkeepEntity);

    PageResult<TcoGaugeUpkeepEntity> pageQuery(TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity);

    List<TcoGaugeUpkeepEntity> list(TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity);

    List<TcoGaugeUpkeepEntity> listByGaugeCode(String gaugeCode);

    boolean endGaugeUpkeep(Integer upkeepId);
}