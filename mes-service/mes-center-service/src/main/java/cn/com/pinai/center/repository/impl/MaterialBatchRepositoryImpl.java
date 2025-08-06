package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialBatchDO;
import cn.com.pinai.center.bean.entity.MaterialBatchEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchQueryEntity;
import cn.com.pinai.center.converter.MaterialBatchConverter;
import cn.com.pinai.center.mapper.MaterialBatchMapper;
import cn.com.pinai.center.repository.MaterialBatchRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 物料产品批次表 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@Repository
@Slf4j
public class MaterialBatchRepositoryImpl extends ServiceImpl<MaterialBatchMapper, MaterialBatchDO> implements
        MaterialBatchRepository {

    @Resource
    private MaterialBatchConverter materialBatchConverter;

    @Override
    public boolean add(MaterialBatchEntity materialBatchEntity) {
        MaterialBatchDO materialBatchDO = materialBatchConverter.entityToDo
                (materialBatchEntity);
        return super.save(materialBatchDO);
    }

    @Override
    public boolean edit(MaterialBatchEntity materialBatchEntity) {
        LambdaUpdateWrapper<MaterialBatchDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(MaterialBatchDO::getId, materialBatchEntity.getId());
        updateWrapper.set(MaterialBatchDO::getBatchNum, materialBatchEntity.getBatchNum());
        updateWrapper.set(MaterialBatchDO::getBatch1Name, materialBatchEntity.getBatch1Name());
        updateWrapper.set(MaterialBatchDO::getBatch2Name, materialBatchEntity.getBatch2Name());
        updateWrapper.set(MaterialBatchDO::getBatch3Name, materialBatchEntity.getBatch3Name());
        updateWrapper.set(MaterialBatchDO::getBatch4Name, materialBatchEntity.getBatch4Name());
        updateWrapper.set(MaterialBatchDO::getDeductType, materialBatchEntity.getDeductType());
        updateWrapper.set(MaterialBatchDO::getIsShutdown, materialBatchEntity.getIsShutdown());
        updateWrapper.set(MaterialBatchDO::getDotNumber, materialBatchEntity.getDotNumber());
        return super.update(new MaterialBatchDO(), updateWrapper);
    }

    @Override
    public PageResult<MaterialBatchEntity> pageQuery(MaterialBatchQueryEntity materialBatchQueryEntity,
                                                     PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialBatchDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialBatchQueryEntity);
        queryWrapper.orderByDesc(MaterialBatchDO::getCreateTime);
        Page<MaterialBatchDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return materialBatchConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<MaterialBatchEntity> list(MaterialBatchQueryEntity materialBatchQueryEntity) {
        LambdaQueryWrapper<MaterialBatchDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialBatchQueryEntity);
        return materialBatchConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public MaterialBatchEntity getbyCode(String materialCode) {
        LambdaQueryWrapper<MaterialBatchDO> queryWrapper = Wrappers.lambdaQuery(MaterialBatchDO.class);
        queryWrapper.eq(MaterialBatchDO::getCode, materialCode);
        return materialBatchConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(Integer materialBatchId) {
        LambdaQueryWrapper<MaterialBatchDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialBatchDO::getId, materialBatchId);
        return super.remove(wrapper);
    }

    @Override
    public MaterialBatchEntity getById(Long id) {
        LambdaQueryWrapper<MaterialBatchDO> queryWrapper = Wrappers.lambdaQuery(MaterialBatchDO.class);
        queryWrapper.eq(MaterialBatchDO::getId, id);
        return materialBatchConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public MaterialBatchEntity getOneByCode(String materialCode) {
        LambdaQueryWrapper<MaterialBatchDO> queryWrapper = Wrappers.lambdaQuery(MaterialBatchDO.class);
        queryWrapper.eq(MaterialBatchDO::getCode, materialCode);
        return materialBatchConverter.doToEntity(super.getOne(queryWrapper));
    }
}