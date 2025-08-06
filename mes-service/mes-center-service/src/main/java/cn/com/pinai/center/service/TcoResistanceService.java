package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoResistanceEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @description TCO电测阻值规则service接口
 * @date 2024/11/04
 * @author ljz
 */
public interface TcoResistanceService {
    boolean add(TcoResistanceEntity entity);

    boolean edit(TcoResistanceEntity entity);

    boolean delete(String id);

    PageResult<TcoResistanceEntity> pageQuery(TcoResistanceQueryEntity queryEntity, PageQueryEntity pageQuery);

    TcoResistanceEntity getByMachineTypeName(String machineTypeName);
}
