package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
*  服务类
* </p>
*
* @author pinai
* @since 2022-04-27 15:17:08
*/
public interface GaugeUpkeepService  {
    void add(GaugeUpkeepEntity gaugeUpkeepEntity);

    void edit(GaugeUpkeepEntity gaugeUpkeepEntity);

    PageResult<GaugeUpkeepEntity> pageQuery(GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity);

    boolean endGaugeUpkeepNew(GaugeUpkeepEntity upkeepEntity, List<Integer> upkeepItems);
}
