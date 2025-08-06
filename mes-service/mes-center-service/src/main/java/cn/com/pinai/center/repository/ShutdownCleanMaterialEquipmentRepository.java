package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ShutdownCleanMaterialEquipmentRepository {

    void add(ShutdownCleanMaterialEquipmentEntity shutdownCleanMaterialEquipmentEntity);

    PageResult<ShutdownCleanMaterialEquipmentEntity> pageQuery(ShutdownCleanMaterialEquipmentQueryEntity shutdownCleanMaterialEquipmentQueryEntity, PageQueryEntity pageQueryEntity);

    ShutdownCleanMaterialEquipmentEntity getOneByEquipmentId(String equipmentId);

    List<ShutdownCleanMaterialEquipmentEntity> allShutdownEquipment();

    boolean updateStatusByEquipmentId(String equipmentId, String status);

    void edit(ShutdownCleanMaterialEquipmentEntity shutdownCleanMaterialEquipmentEntity);
}
