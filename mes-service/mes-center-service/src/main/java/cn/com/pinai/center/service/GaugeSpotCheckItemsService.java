package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author junhe
 * @since 2022-03-04 11:35:07
 */
public interface GaugeSpotCheckItemsService {

    boolean delete(int id);

    boolean add(GaugeSpotCheckItemsEntity gaugeSpotCheckItemsEntity);

    PageResult<GaugeSpotCheckItemsEntity> pageQuery(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeSpotCheckItemsEntity> listQuery(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeSpotCheckItemsEntity> listAll();
}
