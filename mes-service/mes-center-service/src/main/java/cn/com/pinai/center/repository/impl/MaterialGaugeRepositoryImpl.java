package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialGaugeDO;
import cn.com.pinai.center.bean.entity.MaterialGaugeEntity;
import cn.com.pinai.center.bean.entity.MaterialGaugeQueryEntity;
import cn.com.pinai.center.converter.MaterialGaugeConverter;
import cn.com.pinai.center.mapper.MaterialGaugeMapper;
import cn.com.pinai.center.repository.MaterialGaugeRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 料号与磨具关系表 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2024-06-21 10:07:38
 */
@Repository
public class MaterialGaugeRepositoryImpl extends ServiceImpl<MaterialGaugeMapper, MaterialGaugeDO> implements
        MaterialGaugeRepository {

    @Resource
    private MaterialGaugeConverter materialGaugeConverter;

    @Override
    public boolean add(MaterialGaugeEntity materialGaugeEntity) {
        MaterialGaugeDO materialGaugeDO = materialGaugeConverter.entityToDo
                (materialGaugeEntity);
        return super.save(materialGaugeDO);
    }

    @Override
    public boolean edit(MaterialGaugeEntity materialGaugeEntity) {
        LambdaUpdateWrapper<MaterialGaugeDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new MaterialGaugeDO(), updateWrapper);
    }

    @Override
    public PageResult<MaterialGaugeEntity> pageQuery(MaterialGaugeQueryEntity materialGaugeQueryEntity,
                                                     PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialGaugeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialGaugeQueryEntity);
        Page<MaterialGaugeDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return materialGaugeConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<MaterialGaugeEntity> list(MaterialGaugeQueryEntity materialGaugeQueryEntity) {
        LambdaQueryWrapper<MaterialGaugeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialGaugeQueryEntity);
        return materialGaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean deleteById(Long id) {
        return super.removeById(id);
    }

    @Override
    public MaterialGaugeEntity getEntityByMaterialCodeAndGaugeCode(String materialCode, String gaugeCode) {
        LambdaQueryWrapper<MaterialGaugeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialGaugeDO::getMaterialCode, materialCode);
        wrapper.eq(MaterialGaugeDO::getGaugeCode, gaugeCode);
        return materialGaugeConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public List<MaterialGaugeEntity> getListByMaterialCode(String materialCode, String gaugeCode) {
        LambdaQueryWrapper<MaterialGaugeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MaterialGaugeDO::getMaterialCode, materialCode);
        if (!StringUtils.isNullOrEmpty(gaugeCode)) {
            wrapper.eq(MaterialGaugeDO::getGaugeCode, gaugeCode);
        }
        return materialGaugeConverter.dosToEntities(super.list(wrapper));
    }
}