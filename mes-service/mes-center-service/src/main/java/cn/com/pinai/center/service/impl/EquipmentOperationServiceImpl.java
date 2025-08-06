package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.constant.EquipmentOperationResponseCode;
import cn.com.pinai.center.service.EquipmentOperationService;
import cn.com.pinai.center.bean.entity.EquipmentOperationEntity;
import cn.com.pinai.center.bean.entity.EquipmentOperationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.IdGenerator;
import cn.hutool.core.util.IdUtil;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.EquipmentOperationRepository;

import javax.annotation.Resource;
import java.util.List;

/**
 * 设备操作
 *
 * @author
 * @since 2022-01-11 20:06:35
 */
@Service
public class EquipmentOperationServiceImpl implements EquipmentOperationService {

    @Resource
    private EquipmentOperationRepository equipmentOperationRepository;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public EquipmentOperationEntity add(EquipmentOperationEntity equipmentOperationEntity) {
        String equipmentId = equipmentOperationEntity.getEquipmentId();
        Assert.isFalse(equipmentOperationRepository.getEntityByEquipmentId(equipmentId), EquipmentOperationResponseCode.EQUIPMENT_ALREADY_BOUND, equipmentId);
        equipmentOperationEntity.setOperationId(IdUtil.simpleUUID());
        equipmentOperationRepository.add(equipmentOperationEntity);
        return equipmentOperationEntity;
    }

    @Override
    public void edit(EquipmentOperationEntity equipmentOperationEntity) {
        equipmentOperationRepository.edit(equipmentOperationEntity);
    }

    @Override
    public PageResult<EquipmentOperationEntity> pageQuery(EquipmentOperationQueryEntity equipmentOperationQueryEntity, PageQueryEntity pageQueryEntity) {
        return equipmentOperationRepository.pageQuery(equipmentOperationQueryEntity, pageQueryEntity);
    }

    @Override
    public EquipmentOperationEntity getEquipmentOperationByUserId(String userId) {
        return equipmentOperationRepository.getEquipmentOperationByUserId(userId);
    }

    @Override
    public boolean equipmentUnbind(String operationId) {
        return equipmentOperationRepository.equipmentUnbind(operationId);
    }
}