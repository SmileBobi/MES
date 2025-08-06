package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
public interface GaugeUpkeepItemsRepository {

    boolean del(int id);

    boolean add(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity);

    boolean edit(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity);

    PageResult<GaugeUpkeepItemsEntity> pageQuery(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeUpkeepItemsEntity> list(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity);

    GaugeUpkeepItemsEntity getEntityByContent(String content);

    List<GaugeUpkeepItemsEntity> listAll();

    GaugeUpkeepItemsEntity getOneById(Integer id);
}