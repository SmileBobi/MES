package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.resp.PrWpEquipmentOutput;
import cn.com.pinai.center.bean.dataobject.PrWorkProcedureDO;
import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.center.repository.PrWpEquipmentRepository;
import cn.com.pinai.center.bean.dataobject.PrWpEquipmentDO;
import cn.com.pinai.center.mapper.PrWpEquipmentMapper;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.util.List;
import cn.com.pinai.center.converter.PrWpEquipmentConverter;

/**
* <p>
    *  数据操作层
    * </p>
*
* @author 
* @since 2022-01-10 14:29:42
*/
@Repository
public class PrWpEquipmentRepositoryImpl extends ServiceImpl<PrWpEquipmentMapper, PrWpEquipmentDO> implements
        PrWpEquipmentRepository {

    @Resource
    private PrWpEquipmentConverter prWpEquipmentConverter;

    @Override
    public boolean add(PrWpEquipmentEntity prWpEquipmentEntity) {
        PrWpEquipmentDO prWpEquipmentDO = prWpEquipmentConverter.entityToDo
(prWpEquipmentEntity);
        return super.save(prWpEquipmentDO);
    }

    @Override
    public boolean edit(PrWpEquipmentEntity prWpEquipmentEntity) {
        LambdaUpdateWrapper<PrWpEquipmentDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<PrWpEquipmentEntity> pageQuery(PrWpEquipmentQueryEntity prWpEquipmentQueryEntity,
                                                     PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PrWpEquipmentDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(prWpEquipmentQueryEntity);
        Page<PrWpEquipmentDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return prWpEquipmentConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<PrWpEquipmentEntity> list(PrWpEquipmentQueryEntity prWpEquipmentQueryEntity) {
        LambdaQueryWrapper<PrWpEquipmentDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(prWpEquipmentQueryEntity);
        return prWpEquipmentConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<PrWpEquipmentEntity> getEquipmentByCode(String processCode, String workProcedureCode) {
        LambdaQueryWrapper<PrWpEquipmentDO> queryWrapper = Wrappers.lambdaQuery(PrWpEquipmentDO.class);
        queryWrapper.eq(PrWpEquipmentDO::getProcessCode, processCode);
        queryWrapper.eq(PrWpEquipmentDO::getWorkProcedureCode, workProcedureCode);
        queryWrapper.orderByAsc(PrWpEquipmentDO::getWorkProcedureCode);
        return prWpEquipmentConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean deleteByProcessCode(String code) {
        LambdaQueryWrapper<PrWpEquipmentDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PrWpEquipmentDO::getProcessCode, code);
        return super.remove(queryWrapper);
    }

    @Override
    public Boolean addList(List<PrWpEquipmentEntity> equipmentEntities) {
        return super.saveBatch(prWpEquipmentConverter.entitiesToDos(equipmentEntities));
    }
}