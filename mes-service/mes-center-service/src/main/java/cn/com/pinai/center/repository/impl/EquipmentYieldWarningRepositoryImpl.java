package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.EquipmentYieldWarningDO;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningQueryEntity;
import cn.com.pinai.center.converter.EquipmentYieldWarningConverter;
import cn.com.pinai.center.mapper.EquipmentYieldWarningMapper;
import cn.com.pinai.center.repository.EquipmentYieldWarningRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
    * 设备良率预警 数据操作层
    * </p>
*
* @author linpl
* @since 2022-02-22 09:51:48
*/
@Repository
public class EquipmentYieldWarningRepositoryImpl  extends ServiceImpl<EquipmentYieldWarningMapper, EquipmentYieldWarningDO> implements
EquipmentYieldWarningRepository {

    @Resource
    private EquipmentYieldWarningConverter equipmentYieldWarningConverter;

    @Override
    public boolean add(EquipmentYieldWarningEntity equipmentYieldWarningEntity) {
        EquipmentYieldWarningDO equipmentYieldWarningDO = equipmentYieldWarningConverter.entityToDo
(equipmentYieldWarningEntity);
        return super.save(equipmentYieldWarningDO);
    }

    @Override
    public PageResult<EquipmentYieldWarningEntity> pageQuery(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<EquipmentYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(equipmentYieldWarningQueryEntity);
        queryWrapper.orderByDesc(EquipmentYieldWarningDO::getWarningTime);
        Page<EquipmentYieldWarningDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return equipmentYieldWarningConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public Long count(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity) {
        LambdaQueryWrapper<EquipmentYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(equipmentYieldWarningQueryEntity);
        return super.count(queryWrapper);
    }

    @Override
    public List<EquipmentYieldWarningEntity> list(EquipmentYieldWarningQueryEntity equipmentYieldWarningQueryEntity) {
        LambdaQueryWrapper<EquipmentYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(equipmentYieldWarningQueryEntity);
        return equipmentYieldWarningConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public EquipmentYieldWarningEntity getLast(String equipmentId) {
        LambdaQueryWrapper<EquipmentYieldWarningDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(EquipmentYieldWarningDO::getEquipmentId, equipmentId);
        queryWrapper.orderByDesc(EquipmentYieldWarningDO::getId);
        queryWrapper.last("limit 1");
        return equipmentYieldWarningConverter.doToEntity(super.getOne(queryWrapper));
    }
}