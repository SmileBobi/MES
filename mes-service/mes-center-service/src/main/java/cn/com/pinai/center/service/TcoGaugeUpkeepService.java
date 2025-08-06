package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
*  服务类
* </p>
*
* @author pinai
* @since 2022-04-27 15:17:08
*/
public interface TcoGaugeUpkeepService {
    void add(TcoGaugeUpkeepEntity gaugeUpkeepEntity);

    void edit(TcoGaugeUpkeepEntity gaugeUpkeepEntity);

    PageResult<TcoGaugeUpkeepEntity> pageQuery(TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity);
}
