package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialPointDO;
import cn.com.pinai.center.bean.entity.MaterialPointEntity;
import cn.com.pinai.center.bean.entity.MaterialPointQueryEntity;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.converter.MaterialPointConverter;
import cn.com.pinai.center.mapper.MaterialPointMapper;
import cn.com.pinai.center.repository.MaterialPointRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class MaterialPointRepositoryImpl extends ServiceImpl<MaterialPointMapper, MaterialPointDO> implements MaterialPointRepository {
    @Resource
    private MaterialPointConverter materialPointConverter;
    @Resource
    private MaterialPointMapper materialPointMapper;

    @Override
    public boolean add(MaterialPointEntity materialPointEntity) {
        MaterialPointDO materialPointDO = materialPointConverter.entityToDo(materialPointEntity);
        return super.save(materialPointDO);
    }

    @Override
    public PageResult<MaterialPointEntity> pageQuery(MaterialPointQueryEntity materialPointqueryentity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialPointDO> wrapper = MybatisQueryHelper.buildQueryWrapper(materialPointqueryentity);
        wrapper.orderByDesc(MaterialPointDO::getCreateTime);
        Page<MaterialPointDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return materialPointConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    /**
     * 根据序列号查询记录条数
     *
     * @param materialProductionCode
     * @return
     */
    @Override
    public Long countByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<MaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(MaterialPointDO::getOperationType, operationType);
        return super.count(wrapper);
    }

    /**
     * 根据序列号和操作类型按照创建时间倒叙查询
     *
     * @param materialProductionCode
     * @return
     */
    @Override
    public List<MaterialPointEntity> listByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<MaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(MaterialPointDO::getOperationType, operationType);
        wrapper.orderByDesc(MaterialPointDO::getCreateTime);
        return materialPointConverter.dosToEntities(super.list(wrapper));
    }

    /**
     * 根据序列号查询OK记录
     *
     * @param materialProductionCode
     * @return
     */
    @Override
    public List<MaterialPointEntity> listOk(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<MaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(MaterialPointDO::getOperationType, operationType);
        wrapper.eq(MaterialPointDO::getResult, OkNgEnum.OK.getCode());
        return materialPointConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public List<MaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<MaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(MaterialPointDO::getOperationType, operationType);
        return materialPointConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public MaterialPointEntity getOneByConditions(String materialProductionCode, String point, String operationType) {
        LambdaQueryWrapper<MaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(MaterialPointDO::getPointId, point);
        wrapper.eq(MaterialPointDO::getOperationType, operationType);
        return materialPointConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public boolean edit(MaterialPointEntity materialPointEntity) {
        LambdaUpdateWrapper<MaterialPointDO> wrapper = Wrappers.lambdaUpdate();
        wrapper.eq(MaterialPointDO::getId, materialPointEntity.getId());
        wrapper.set(MaterialPointDO::getResult, materialPointEntity.getResult());
        wrapper.set(MaterialPointDO::getExtraInfo, materialPointEntity.getExtraInfo());
        wrapper.set(MaterialPointDO::getUpdateTime, new Date());
        wrapper.set(MaterialPointDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(wrapper);
    }

    @Override
    public boolean batchUpdate(List<MaterialPointEntity> updateMaterialPointEntities) {
        return super.updateBatchById(materialPointConverter.entitiesToDos(updateMaterialPointEntities));
    }

    @Override
    public boolean deleteByMaterialProduce(String materialProductionCode) {
        LambdaUpdateWrapper<MaterialPointDO> wrapper = Wrappers.lambdaUpdate();
        wrapper.eq(MaterialPointDO::getMaterialProductionCode, materialProductionCode);
        return super.remove(wrapper);
    }
}
