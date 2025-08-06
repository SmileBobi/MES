package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.EquipmentOperationEntity;
import cn.com.pinai.center.bean.entity.EquipmentOperationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
*  数据操作层
* </p>
*
* @author 
* @since 2022-01-11 20:06:35
*/
public interface EquipmentOperationRepository {

    boolean add(EquipmentOperationEntity equipmentOperationEntity);

    boolean edit(EquipmentOperationEntity equipmentOperationEntity);

    boolean getEntityByEquipmentId(String equip);

    PageResult<EquipmentOperationEntity> pageQuery(EquipmentOperationQueryEntity equipmentOperationQueryEntity, PageQueryEntity pageQueryEntity);

    List<EquipmentOperationEntity> list(EquipmentOperationQueryEntity equipmentOperationQueryEntity);

    EquipmentOperationEntity getEquipmentOperationByUserId(String userId);

    boolean equipmentUnbind(String operationId);
}