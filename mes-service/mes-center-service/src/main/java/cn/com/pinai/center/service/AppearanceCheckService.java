package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.PreProcessTraceabilityOutInfo;
import cn.com.pinai.center.bean.entity.AppearanceCheckEntity;
import cn.com.pinai.center.bean.entity.AppearanceCheckQueryEntity;
import cn.com.pinai.center.bean.entity.CuDataEntity;
import cn.com.pinai.center.bean.entity.PunchShapeEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 外形校验记录表 服务类
* </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
public interface AppearanceCheckService {
    List<AppearanceCheckEntity> add(AppearanceCheckEntity appearanceCheckEntity, List<CuDataEntity> dataEntities);

    void edit(AppearanceCheckEntity appearanceCheckEntity);

    PageResult<AppearanceCheckEntity> pageQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<PunchShapeEntity> check(AppearanceCheckEntity appearanceCheckEntity);

    List<AppearanceCheckEntity> listQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity);

    List<PreProcessTraceabilityOutInfo> preProcessTraceability(String materialProductionCode);
}
