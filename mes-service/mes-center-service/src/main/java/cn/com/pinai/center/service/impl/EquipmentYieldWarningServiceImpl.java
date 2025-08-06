package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningQueryEntity;
import cn.com.pinai.center.repository.EquipmentYieldWarningRepository;
import cn.com.pinai.center.service.EquipmentYieldWarningService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.IdGenerator;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
* <p>
* 设备良率预警 服务实现类
* </p>
*
* @author linpl
* @since 2022-02-22 09:51:48
*/
@Service
public class EquipmentYieldWarningServiceImpl implements EquipmentYieldWarningService {

    @Resource
    private EquipmentYieldWarningRepository equipmentYieldWarningRepository;
//    @Resource
//    private IdGenerator idGenerator;

    @Override
    public void add(EquipmentYieldWarningEntity equipmentYieldWarningEntity) {
        // 生成序列号
//        equipmentYieldWarningEntity.setWarningId(idGenerator.generatorEquipmentYieldWarningCode());
        equipmentYieldWarningEntity.setWarningTime(new Date());
        equipmentYieldWarningRepository.add(equipmentYieldWarningEntity);
    }

    @Override
    public PageResult<EquipmentYieldWarningEntity> pageQuery(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return equipmentYieldWarningRepository.pageQuery(equipmentYieldWarningQueryEntity, pageQueryEntity);
    }

    @Override
    public Long getWarningTotal(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity) {
        return equipmentYieldWarningRepository.count(equipmentYieldWarningQueryEntity);
    }

    @Override
    public List<EquipmentYieldWarningEntity> list(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity) {
        return equipmentYieldWarningRepository.list(equipmentYieldWarningQueryEntity);
    }

    @Override
    public EquipmentYieldWarningEntity getLast(String equipmentId) {
        return equipmentYieldWarningRepository.getLast(equipmentId);
    }
}