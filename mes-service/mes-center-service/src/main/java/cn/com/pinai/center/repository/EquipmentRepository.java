package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.EquipmentQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface EquipmentRepository {

    boolean add(EquipmentEntity entity);

    boolean edit(EquipmentEntity entity);

    boolean delete(String orderId);

    PageResult<EquipmentEntity> pageQuery(EquipmentQueryEntity entity);

    List<EquipmentEntity> listQuery(EquipmentQueryEntity entity);

    boolean getResultByProductionLineId(String productionLineId);

    EquipmentEntity getEntityByEquipmentId(String identifyingId);

    EquipmentEntity getReviewEntity(String identifyingId);

    boolean editStatus(Integer status, String equipmentId);

    boolean review(String equipmentId);

    boolean againstReview(String equipmentId);

    List<EquipmentEntity> getMayBindEquipment();

    List<EquipmentEntity> list(EquipmentQueryEntity equipmentQueryEntity);

    List<EquipmentEntity> queryAll();

    List<EquipmentEntity> listLaserWeldAvailable();

    List<EquipmentEntity> listCCDAvailable();
}
