package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 工站良率预警 服务类
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
public interface StationYieldWarningService {

    void add(StationYieldWarningEntity entity);

    PageResult<StationYieldWarningEntity> pageQuery(StationYieldWarningQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    List<StationYieldWarningEntity> listQuery(StationYieldWarningQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

}
