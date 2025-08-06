package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementEntity;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @description TCO电测数据service接口
 * @date 2024/11/05
 * author ljz
 */
public interface TcoElectricalMeasurementService {
    boolean add(TcoElectricalMeasurementEntity entity);

    boolean delete(String id);

    PageResult<TcoElectricalMeasurementEntity> pageQuery(TcoElectricalMeasurementQueryEntity queryEntity, PageQueryEntity pageQuery);

    void updateB();
}
