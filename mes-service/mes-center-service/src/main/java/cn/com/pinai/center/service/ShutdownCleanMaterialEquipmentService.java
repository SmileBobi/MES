package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface ShutdownCleanMaterialEquipmentService {

    void add(ShutdownCleanMaterialEntity entity);

    PageResult<ShutdownCleanMaterialEquipmentEntity> pageQuery(ShutdownCleanMaterialEquipmentQueryEntity ShutdownCleanMaterialEquipmentQueryEntity, PageQueryEntity pageQueryEntity);

    ShutdownCleanMaterialEquipmentEntity getOneByEquipmentId(String equipmentId);

}
