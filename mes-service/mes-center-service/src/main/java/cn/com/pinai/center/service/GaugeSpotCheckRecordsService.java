package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeEngineerEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckRecordsEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;


/**
 * <p>
 * 服务类
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
public interface GaugeSpotCheckRecordsService {

    PageResult<GaugeSpotCheckRecordsEntity> pageQuery(GaugeSpotCheckQueryEntity gaugeSpotCheckQueryEntity, PageQueryEntity pageQueryEntity);

}
