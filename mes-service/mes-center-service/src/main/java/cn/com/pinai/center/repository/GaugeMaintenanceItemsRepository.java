package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface GaugeMaintenanceItemsRepository {

    boolean del(int id);

    boolean add(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity);

    boolean edit(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity);

    PageResult<GaugeMaintenanceItemsEntity> pageQuery(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeMaintenanceItemsEntity> list(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity);

    GaugeMaintenanceItemsEntity getEntityByContent(String content);

    List<GaugeMaintenanceItemsEntity> listAll();

    GaugeMaintenanceItemsEntity getOneById(Integer id);
}