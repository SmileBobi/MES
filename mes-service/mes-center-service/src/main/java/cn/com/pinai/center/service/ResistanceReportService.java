package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
public interface ResistanceReportService {

    Response resistanceReport(ResistanceReceiveDataEntity entity);
}
