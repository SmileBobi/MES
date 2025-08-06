package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialBillDO;
import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.entity.MaterialBillEntity;
import cn.com.pinai.center.bean.entity.MaterialBillQueryEntity;
import cn.com.pinai.center.converter.MaterialBillConverter;
import cn.com.pinai.center.mapper.MaterialBillMapper;
import cn.com.pinai.center.repository.MaterialBillRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 物料清单表 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2023-05-30 09:23:14
 */
@Repository
public class MaterialBillRepositoryImpl extends ServiceImpl<MaterialBillMapper, MaterialBillDO> implements
        MaterialBillRepository {

    @Resource
    private MaterialBillConverter materialBillConverter;

    @Resource
    private MaterialBillMapper materialBillMapper;

    @Override
    public boolean add(MaterialBillEntity materialBillEntity) {
        MaterialBillDO materialBillDO = materialBillConverter.entityToDo
                (materialBillEntity);
        return super.save(materialBillDO);
    }

    @Override
    public boolean edit(MaterialBillEntity materialBillEntity) {
        LambdaUpdateWrapper<MaterialBillDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(MaterialBillDO::getId,materialBillEntity.getId());
        updateWrapper.set(MaterialBillDO::getDosage,materialBillEntity.getDosage());
        updateWrapper.set(MaterialBillDO::getCompany,materialBillEntity.getCompany());
        return super.update(new MaterialBillDO(), updateWrapper);
    }

    @Override
    public PageResult<MaterialBillEntity> pageQuery(MaterialBillQueryEntity materialBillQueryEntity,
                                                    PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialBillQueryEntity);
        queryWrapper.orderByDesc(MaterialBillDO::getCreateTime);
        Page<MaterialBillDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return materialBillConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<MaterialBillEntity> list(MaterialBillQueryEntity materialBillQueryEntity) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialBillQueryEntity);
        return materialBillConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public MaterialBillEntity getByEntity(MaterialBillEntity materialBillEntity) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = Wrappers.lambdaQuery(MaterialBillDO.class);
        queryWrapper.eq(MaterialBillDO::getMaterialCode, materialBillEntity.getMaterialCode());
        queryWrapper.eq(MaterialBillDO::getTcoMaterialCode, materialBillEntity.getTcoMaterialCode());
        queryWrapper.eq(MaterialBillDO::getBillState, ReviewStatusEnum.SUCCEED.getStatus());
        return materialBillConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MaterialBillEntity> getByMaterialCode(String materialCode) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialBillDO::getMaterialCode, materialCode);
        queryWrapper.orderByAsc(MaterialBillDO::getBillState);
        return materialBillConverter.dosToEntities(materialBillMapper.selectList(queryWrapper));
    }

    @Override
    public MaterialBillEntity getByTcoMaterialCode(String tcoMaterialCode) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = Wrappers.lambdaQuery(MaterialBillDO.class);
        queryWrapper.eq(MaterialBillDO::getTcoMaterialCode, tcoMaterialCode);
        return materialBillConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public MaterialBillEntity getById(Long id) {
        return materialBillConverter.doToEntity(materialBillMapper.selectById(id));
    }

    @Override
    public boolean update(MaterialBillEntity materialEntity) {
        MaterialBillDO materialDo = materialBillConverter.entityToDo(materialEntity);
        return super.updateById(materialDo);
    }

    @Override
    public boolean delById(Long id) {
        return materialBillMapper.deleteById(id) >= 0;
    }

    @Override
    public MaterialBillEntity getByCode(String materialCode, String tcoMaterialCode) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = Wrappers.lambdaQuery(MaterialBillDO.class);
        queryWrapper.eq(MaterialBillDO::getMaterialCode, materialCode);
        queryWrapper.eq(MaterialBillDO::getTcoMaterialCode, tcoMaterialCode);
        return materialBillConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MaterialBillEntity> getReviewedMaterialBill(String materialCode) {
        LambdaQueryWrapper<MaterialBillDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialBillDO::getMaterialCode, materialCode);
        queryWrapper.eq(MaterialBillDO::getBillState,1);
        queryWrapper.orderByAsc(MaterialBillDO::getBillState);
        return materialBillConverter.dosToEntities(materialBillMapper.selectList(queryWrapper));
    }
}
