package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordQueryEntity;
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
public interface GaugeMaintenanceRecordRepository {

    boolean add(GaugeMaintenanceRecordEntity gaugeMaintenanceRecordEntity);

    PageResult<GaugeMaintenanceRecordEntity> pageQuery(GaugeMaintenanceRecordQueryEntity gaugeMaintenanceRecordQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeMaintenanceRecordEntity> listByGaugeCode(String gaugeCode);

    GaugeMaintenanceRecordEntity getOneById(Integer id);

    GaugeMaintenanceRecordEntity getOneByCodeAndStatus(String gaugeCode);

    boolean edit(GaugeMaintenanceRecordEntity recordEntity);
}