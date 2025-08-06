package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.EquipmentOperationEntity;
import cn.com.pinai.center.bean.entity.EquipmentOperationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* <p>
*  服务类
* </p>
*
* @author 
* @since 2022-01-11 20:06:35
*/
public interface EquipmentOperationService  {
    EquipmentOperationEntity add(EquipmentOperationEntity equipmentOperationEntity);

    void edit(EquipmentOperationEntity equipmentOperationEntity);

    PageResult<EquipmentOperationEntity> pageQuery(EquipmentOperationQueryEntity equipmentOperationQueryEntity, PageQueryEntity
            pageQueryEntity);

    EquipmentOperationEntity getEquipmentOperationByUserId(String userId);

    boolean equipmentUnbind(String operationId);
}
