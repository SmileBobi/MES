package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * <p>
 * 冶具维修预警 服务类
 * </p>
 *
 * @author junhe
 * @since 2024-03-15 09:51:48
 */
public interface GaugeMaintenanceWarningService {

    PageResult<GaugeMaintenanceWarningEntity> pageQuery(GaugeMaintenanceWarningQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    long getWarningTotal();
}
