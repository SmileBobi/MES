package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;

import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.enums.EquipmentWarningTypeEnum;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.EquipmentWarningRepository;
import cn.com.pinai.center.service.EquipmentWarningServiceI;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EquipmentWarningServiceImpl implements EquipmentWarningServiceI{

    @Resource
    private EquipmentWarningRepository equipmentWarningRepository;

    @Resource
    private EquipmentRepository equipmentRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(EquipmentWarningEntity entity) {
        String equipmentId = entity.getEquipmentId();
        EquipmentEntity equipment = equipmentRepository.getEntityByEquipmentId(equipmentId);
        Assert.notNull(equipment, EquipmentResponseCode.EQUIPMENT_NO_EXIST, equipmentId);
        entity.setEquipmentName(equipment.getName());
        entity.setWarningType(EquipmentWarningTypeEnum.TYPE_3.getStatus());
        entity.setWarningCode("UR01");
        entity.setCreateTime(new Date());
        entity.setCreateUser(TokenHelper.getUserId());
        equipmentWarningRepository.add(entity);
    }


    @Override
    public PageResult<EquipmentWarningEntity> pageQuery(EquipmentWarningQueryEntity entity, PageQueryEntity pageQueryEntity) {
        //获取是否有打印人
        if (StrUtil.isNotBlank(entity.getCreateUserName())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), entity.getCreateUserName());
            if (CollectionUtil.isNotEmpty(infoList)) {
                entity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<EquipmentWarningEntity> pageResult = equipmentWarningRepository.pageQuery(entity,pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<EquipmentWarningEntity> queryAll() {
        return equipmentWarningRepository.queryAll();
    }

    @Override
    public List<EquipmentWarningEntity> listQuery(EquipmentWarningQueryEntity entity) {
        //获取是否有打印人
        if (StrUtil.isNotBlank(entity.getCreateUserName())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), entity.getCreateUserName());
            if (CollectionUtil.isNotEmpty(infoList)) {
                entity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<EquipmentWarningEntity> data = equipmentWarningRepository.listAll(entity);
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public EquipmentWarningEntity getOneById(Long id) {
        return equipmentWarningRepository.getOneById(id);
    }
    
}
