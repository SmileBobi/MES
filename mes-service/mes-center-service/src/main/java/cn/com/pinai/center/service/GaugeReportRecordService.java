package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeReportRecordQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * 治具报工记录服务类
 *
 * @author pinai
 * @since 2024-04-26 11:35:07
 */
public interface GaugeReportRecordService {

    boolean delete(String id);

    boolean add(GaugeReportRecordEntity gaugeReportRecordEntity);

    PageResult<GaugeReportRecordEntity> pageQuery(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeReportRecordEntity> listQuery(GaugeReportRecordQueryEntity gaugeReportRecordQueryEntity);

}
