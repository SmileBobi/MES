package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.Response;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
public interface CCDReportService {

    /**
     * CCD数据传输
     * @param entity
     * @return
     */
    Response CCDReport(CCDReceiveDataEntity entity);

    /**
     * CCD数据统计
     * @param entity
     * @return
     */
    ReportCensusEntity CCDCensus(CensusDataEntity entity);

    /**
     * CCD数据校验
     * @param entity
     * @return
     */
    Response checkReport(CheckReportDataEntity entity);

    /**
     * 自动化焊接线CCD数据校验
     * @param entity
     * @return
     */
    Response CCDNewReport(TfofCCDReportEntity entity);
}
