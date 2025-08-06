package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 工站良率预警 数据操作层
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
public interface StationYieldWarningRepository {

    boolean add(StationYieldWarningEntity stationYieldWarningEntity);

    PageResult<StationYieldWarningEntity> pageQuery(StationYieldWarningQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    StationYieldWarningEntity getOneByDateAndReport(Date yesterdayZeroHour, String reportType);

    boolean edit(StationYieldWarningEntity yesterdayWarningEntity);

    List<StationYieldWarningEntity> listQuery(StationYieldWarningQueryEntity stationYieldWarningQueryEntity, PageQueryEntity pageQueryEntity);
}