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
public interface NTCReportService {

    /**
     * NTC数据传输
     * @param entity
     * @return
     */
    Response NTCReport(NTCReceiveDataEntity entity);

    Response checkReport(CheckReportDataEntity entity);
}
