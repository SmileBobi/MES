package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoGaugeMachineEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * @description TCO治具与机种关联repository接口
 * @date 2024/11/18
 * author ljz
 */
public interface TcoGaugeMachineRepository {
    boolean add(TcoGaugeMachineEntity entity);

    boolean edit(TcoGaugeMachineEntity entity);

    boolean delete(String id);

    PageResult<TcoGaugeMachineEntity> pageQuery(TcoGaugeMachineQueryEntity queryEntity, PageQueryEntity pageQuery);

    TcoGaugeMachineEntity getOne(String gaugeCode, String machineTypeName);

    List<TcoGaugeMachineEntity> listByGaugeCode(String gaugeCode);
}
