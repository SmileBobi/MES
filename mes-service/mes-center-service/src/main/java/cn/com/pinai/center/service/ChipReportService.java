package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.Response;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author sw
 * @since 2023-10-12 10:50:23
 */
public interface ChipReportService {

    /**
     * 开胶检测数据传输
     * @param entity
     * @return
     */
    Response ChipReport(ChipReceiveDataEntity entity);

    /**
     * 开胶检测数据校验
     * @param entity
     * @return
     */
    Response checkReport(CheckReportDataEntity entity);
}
