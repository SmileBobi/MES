package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface GaugeMaintenanceItemsService {

    boolean delete(int id);

    boolean add(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity);

    boolean edit(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity);

    PageResult<GaugeMaintenanceItemsEntity> pageQuery(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeMaintenanceItemsEntity> listQuery(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeMaintenanceItemsEntity> listAll();
}
