package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 冶具保养预警 服务类
 * </p>
 *
 * @author junhe
 * @since 2024-03-15 09:51:48
 */
public interface GaugeUpkeepWarningService {

    PageResult<GaugeUpkeepWarningEntity> pageQuery(GaugeUpkeepWarningQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    long getWarningTotal();
}
