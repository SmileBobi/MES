package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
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
public interface GaugeSpotCheckItemsRepository {

    boolean del(int id);

    boolean add(GaugeSpotCheckItemsEntity gaugeSpotCheckItemsEntity);

    PageResult<GaugeSpotCheckItemsEntity> pageQuery(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeSpotCheckItemsEntity> list(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity);

    GaugeSpotCheckItemsEntity getEntityByContentAndType(Integer spotCheckType,String content);

    List<GaugeSpotCheckItemsEntity> listAll();

    GaugeSpotCheckItemsEntity getOneById(Integer id);
}