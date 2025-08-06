package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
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
public interface GaugeUpkeepItemsService {

    boolean delete(int id);

    boolean add(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity);

    boolean edit(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity);

    PageResult<GaugeUpkeepItemsEntity> pageQuery(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeUpkeepItemsEntity> listQuery(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeUpkeepItemsEntity> listAll();
}
