package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author junhe
 * @since 2022-03-12 11:35:07
 */
public interface GaugeMaintenanceWarningRepository {

    void add(GaugeMaintenanceWarningEntity gaugeMaintenanceWarningEntity);

    List<GaugeMaintenanceWarningEntity> warningList();

    PageResult<GaugeMaintenanceWarningEntity> pageQuery(GaugeMaintenanceWarningQueryEntity gaugeMaintenanceWarningQueryEntity, PageQueryEntity pageQueryEntity);

    long count();

    void updateStatus(String gaugeCode);

    void updateTime(String gaugeCode,Integer timeoutDuration);

}