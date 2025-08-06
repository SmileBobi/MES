package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.EquipmentWarningDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.EquipmentWarningConverter;
import cn.com.pinai.center.mapper.EquipmentWarningMapper;
import cn.com.pinai.center.repository.EquipmentWarningRepository;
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

@Repository
public class EquipmentWarningRepositoryImpl extends ServiceImpl<EquipmentWarningMapper, EquipmentWarningDO> implements EquipmentWarningRepository {


    @Resource
    private EquipmentWarningConverter equipmentWarningConverter;

    @Resource
    private EquipmentWarningMapper equipmentWarningMapper;

    @Override
    public boolean add(EquipmentWarningEntity entity) {
        return super.save(equipmentWarningConverter.entityToDo(entity));
    }


    @Override
    public PageResult<EquipmentWarningEntity> pageQuery(EquipmentWarningQueryEntity entity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<EquipmentWarningDO> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByDesc(EquipmentWarningDO::getCreateTime);
        Page<EquipmentWarningDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return equipmentWarningConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public List<EquipmentWarningEntity> queryAll() {
        LambdaQueryWrapper<EquipmentWarningDO> wrapper = Wrappers.lambdaQuery();
        return equipmentWarningConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public List<EquipmentWarningEntity> listAll(EquipmentWarningQueryEntity entity) {
        LambdaQueryWrapper<EquipmentWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        return equipmentWarningConverter.dosToEntities(this.list(queryWrapper));
    }

    @Override
    public EquipmentWarningEntity getOneById(Long id) {
        return equipmentWarningConverter.doToEntity(equipmentWarningMapper.selectById(id));
    }
}
