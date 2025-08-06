package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialFirmDO;
import cn.com.pinai.center.bean.entity.MaterialFirmEntity;
import cn.com.pinai.center.bean.entity.MaterialFirmQueryEntity;
import cn.com.pinai.center.converter.MaterialFirmConverter;
import cn.com.pinai.center.mapper.MaterialFirmMapper;
import cn.com.pinai.center.repository.MaterialFirmRepository;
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

/**
 * @author ljz
 */
@Repository
public class MaterialFirmRepositoryImpl extends ServiceImpl<MaterialFirmMapper, MaterialFirmDO> implements MaterialFirmRepository {

    @Resource
    private MaterialFirmConverter materialFirmConverter;

    @Resource
    private MaterialFirmMapper materialFirmMapper;

    @Override
    public boolean add(MaterialFirmEntity MaterialFirmEntity) {
        MaterialFirmDO MaterialFirmDO = materialFirmConverter.entityToDo(MaterialFirmEntity);
        return super.save(MaterialFirmDO);
    }

    @Override
    public PageResult<MaterialFirmEntity> pageQuery(MaterialFirmQueryEntity MaterialFirmQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialFirmDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(MaterialFirmQueryEntity);
        queryWrapper.orderByDesc(MaterialFirmDO::getCreateTime);
        Page<MaterialFirmDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<MaterialFirmDO> pageResult = super.page(page, queryWrapper);
        return materialFirmConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public MaterialFirmEntity getOneById(Long id) {
        LambdaQueryWrapper<MaterialFirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialFirmDO::getId, id);
        return materialFirmConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<MaterialFirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialFirmDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(MaterialFirmEntity materialFirmEntity) {
        LambdaUpdateWrapper<MaterialFirmDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialFirmDO::getId, materialFirmEntity.getId());
        updateWrapper.set(MaterialFirmDO::getMaterialCode, materialFirmEntity.getMaterialCode());
        updateWrapper.set(MaterialFirmDO::getFirm, materialFirmEntity.getFirm());
        updateWrapper.set(MaterialFirmDO::getUpdateTime, new Date());
        updateWrapper.set(MaterialFirmDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new MaterialFirmDO(), updateWrapper);
    }

    @Override
    public MaterialFirmEntity getOne(String materialCode, String firm) {
        LambdaQueryWrapper<MaterialFirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialFirmDO::getMaterialCode, materialCode);
        queryWrapper.eq(MaterialFirmDO::getFirm, firm);
        return materialFirmConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MaterialFirmEntity> listByMaterialCode(String materialCode) {
        LambdaQueryWrapper<MaterialFirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialFirmDO::getMaterialCode, materialCode);
        return materialFirmConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialFirmEntity> listAllFirms() {
        LambdaQueryWrapper<MaterialFirmDO> queryWrapper = Wrappers.lambdaQuery();
        return materialFirmConverter.dosToEntities(super.list(queryWrapper));
    }
}
