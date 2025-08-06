package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementEntity;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * @description TCO电测数据repository接口
 * @date 2024/11/05
 * author ljz
 */
public interface TcoElectricalMeasurementRepository {
    boolean add(TcoElectricalMeasurementEntity entity);

    boolean delete(String id);

    PageResult<TcoElectricalMeasurementEntity> pageQuery(TcoElectricalMeasurementQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    boolean addBatch(List<TcoElectricalMeasurementEntity> list);

    List<TcoElectricalMeasurementEntity> listNgData();

    boolean updateById(TcoElectricalMeasurementEntity item);
}
