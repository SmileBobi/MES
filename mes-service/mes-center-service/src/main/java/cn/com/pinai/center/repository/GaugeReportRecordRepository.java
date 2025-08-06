package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeReportRecordQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * 治具报工记录数据操作层
 *
 * @author pinai
 * @since 2024-04-26 11:35:07
 */
public interface GaugeReportRecordRepository {

    boolean del(String id);

    boolean add(GaugeReportRecordEntity gaugeReportRecordEntity);

    PageResult<GaugeReportRecordEntity> pageQuery(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeReportRecordEntity> list(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity);

    List<GaugeReportRecordEntity> getGaugeMaxDate();
}