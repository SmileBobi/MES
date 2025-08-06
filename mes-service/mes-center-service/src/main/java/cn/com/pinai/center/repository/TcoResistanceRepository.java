package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoResistanceEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @description TCO电测阻值规则repository接口
 * @date 2024/11/04
 * author ljz
 */
public interface TcoResistanceRepository {
    boolean add(TcoResistanceEntity entity);

    boolean edit(TcoResistanceEntity entity);

    boolean delete(String id);

    PageResult<TcoResistanceEntity> pageQuery(TcoResistanceQueryEntity queryEntity, PageQueryEntity pageQuery);

    TcoResistanceEntity getByMachineTypeId(String equipmentId);


    TcoResistanceEntity getByMachineTypeName(String machineTypeName);

    TcoResistanceEntity getByMachineTypeNameAndStatus(String machineTypeName, Integer status);

    boolean updateStatus(String machineTypeName, Integer status);
}
