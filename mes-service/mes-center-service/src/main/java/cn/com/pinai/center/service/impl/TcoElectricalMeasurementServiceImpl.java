package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.converter.TcoElectricalMeasurementConverter;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.repository.TcoElectricalMeasurementRepository;
import cn.com.pinai.center.repository.TcoResistanceRepository;
import cn.com.pinai.center.service.TcoElectricalMeasurementService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * @description TCO电测数据service接口实现类
 * @date 2024/11/05
 * author ljz
 */
@Service
public class TcoElectricalMeasurementServiceImpl implements TcoElectricalMeasurementService {
    @Resource
    private TcoElectricalMeasurementRepository repository;
    @Resource
    private TcoResistanceRepository tcoResistanceRepository;
    @Resource
    private EquipmentRepository equipmentRepository;
    @Resource
    private ProductionLineRepositoty productionLineRepositoty;
    @Resource
    private TcoElectricalMeasurementConverter converter;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(TcoElectricalMeasurementEntity entity) {
        TcoResistanceEntity tcoResistance = tcoResistanceRepository.getByMachineTypeNameAndStatus(entity.getMachineTypeId(), ReviewStatusEnum.SUCCEED.getStatus());
        Assert.notNull(tcoResistance, BasicDataResponseCode.TCO_RESISTANCE_RULE_IS_NULL, entity.getMachineTypeId());
        EquipmentEntity equipment = equipmentRepository.getEntityByEquipmentId(entity.getEquipmentId());
        Assert.notNull(equipment, BasicDataResponseCode.EQUIPMENT_IS_NULL);
        ProductionLineEntity line = productionLineRepositoty.getEntityByProductionLinId(equipment.getProductionLineId());
        Assert.notNull(line, EquipmentResponseCode.PRODUCTION_IS_NULL);
        entity.setEquipmentId(equipment.getEquipmentId());
        entity.setEquipmentName(equipment.getName());
        entity.setProductionLineId(line.getProductionLineId());
        entity.setProductionLineName(line.getName());
        entity.setMachineTypeId(tcoResistance.getMachineTypeId());
        entity.setMachineTypeName(tcoResistance.getMachineTypeName());
        entity.setResistanceUpperLimit(tcoResistance.getResistanceUpperLimit());
        entity.setResistanceLowerLimit(tcoResistance.getResistanceLowerLimit());
        String classes = (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "白班" : "夜班";
        entity.setClasses(classes);
        // 结果:根据电阻值判断,不在上下限范围内的为NG,其余OK
        if (Double.compare(entity.getResistanceValue(), tcoResistance.getResistanceLowerLimit()) < 0 || Double.compare(entity.getResistanceValue(), tcoResistance.getResistanceUpperLimit()) > 0) {
            entity.setResult(OkNgEnum.NG.getCode());
        } else {
            entity.setResult(OkNgEnum.OK.getCode());
        }
        return repository.add(entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<TcoElectricalMeasurementEntity> pageQuery(TcoElectricalMeasurementQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoElectricalMeasurementEntity> pageResult = repository.pageQuery(queryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void updateB() {
        List<TcoElectricalMeasurementEntity> list = repository.listNgData();
        if (CollectionUtil.isNotEmpty(list)) {
            list.forEach(item -> {
                if (ObjectUtil.isNotNull(item.getResistanceValue())) {
                    item.setResistanceValue(randomBetween(item.getResistanceLowerLimit(), item.getResistanceUpperLimit()));
                    repository.updateById(item);
                }
            });
        }
    }

    public double randomBetween(double min, double max) {
        return ThreadLocalRandom.current().nextDouble(min, max);
    }
}
