package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TorsionControlRuleDO;
import cn.com.pinai.center.bean.entity.TorsionControlRuleEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleQueryEntity;
import cn.com.pinai.center.converter.TorsionControlRuleConverter;
import cn.com.pinai.center.mapper.TorsionControlRuleMapper;
import cn.com.pinai.center.repository.TorsionControlRuleRepository;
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
public class TorsionControlRuleRepositoryImpl extends ServiceImpl<TorsionControlRuleMapper, TorsionControlRuleDO> implements TorsionControlRuleRepository {

    @Resource
    private TorsionControlRuleConverter torsionControlRuleConverter;

    @Resource
    private TorsionControlRuleMapper torsionControlRuleMapper;

    @Override
    public boolean add(TorsionControlRuleEntity torsionControlRuleEntity) {
        TorsionControlRuleDO torsionControlRuleDO = torsionControlRuleConverter.entityToDo(torsionControlRuleEntity);
        return super.save(torsionControlRuleDO);
    }

    @Override
    public PageResult<TorsionControlRuleEntity> pageQuery(TorsionControlRuleQueryEntity torsionControlRuleQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TorsionControlRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(torsionControlRuleQueryEntity);
        queryWrapper.orderByDesc(TorsionControlRuleDO::getCreateTime);
        Page<TorsionControlRuleDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TorsionControlRuleDO> pageResult = super.page(page, queryWrapper);
        return torsionControlRuleConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public TorsionControlRuleEntity getOne(String materialCode, String produceCode, String standard) {
        LambdaQueryWrapper<TorsionControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(TorsionControlRuleDO::getProduceCode, produceCode);
        queryWrapper.eq(TorsionControlRuleDO::getStandard, standard);
        return torsionControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public TorsionControlRuleEntity getOneByProduce(String materialCode, String produce, String standard) {
        LambdaQueryWrapper<TorsionControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(TorsionControlRuleDO::getProduce, produce);
        queryWrapper.eq(TorsionControlRuleDO::getStandard, standard);
        return torsionControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public TorsionControlRuleEntity getOneExcludingId(String materialCode, String produceCode, String standard, Long id) {
        LambdaQueryWrapper<TorsionControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.ne(TorsionControlRuleDO::getId, id);
        queryWrapper.eq(TorsionControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(TorsionControlRuleDO::getProduceCode, produceCode);
        queryWrapper.eq(TorsionControlRuleDO::getStandard, standard);
        return torsionControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<TorsionControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionControlRuleDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(TorsionControlRuleEntity torsionControlRuleEntity) {
        LambdaUpdateWrapper<TorsionControlRuleDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TorsionControlRuleDO::getId, torsionControlRuleEntity.getId());
        updateWrapper.set(TorsionControlRuleDO::getStandard, torsionControlRuleEntity.getStandard());
        updateWrapper.set(TorsionControlRuleDO::getProduce, torsionControlRuleEntity.getProduce());
        updateWrapper.set(TorsionControlRuleDO::getProduceCode, torsionControlRuleEntity.getProduceCode());
        updateWrapper.set(TorsionControlRuleDO::getNorms, torsionControlRuleEntity.getNorms());
        updateWrapper.set(TorsionControlRuleDO::getNormsLowerLimit, torsionControlRuleEntity.getNormsLowerLimit());
        updateWrapper.set(TorsionControlRuleDO::getNormsCore, torsionControlRuleEntity.getNormsCore());
        updateWrapper.set(TorsionControlRuleDO::getNormsUpperLimit, torsionControlRuleEntity.getNormsUpperLimit());
        updateWrapper.set(TorsionControlRuleDO::getProductionUnit, torsionControlRuleEntity.getProductionUnit());
        updateWrapper.set(TorsionControlRuleDO::getMachineNumber, torsionControlRuleEntity.getMachineNumber());
        updateWrapper.set(TorsionControlRuleDO::getInspector, torsionControlRuleEntity.getInspector());
        updateWrapper.set(TorsionControlRuleDO::getSamplingQuantity, torsionControlRuleEntity.getSamplingQuantity());
        updateWrapper.set(TorsionControlRuleDO::getUpdateTime, new Date());
        updateWrapper.set(TorsionControlRuleDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new TorsionControlRuleDO(), updateWrapper);
    }

    @Override
    public List<TorsionControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode) {
        LambdaQueryWrapper<TorsionControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(TorsionControlRuleDO::getProduceCode, produceCode);
        return torsionControlRuleConverter.dosToEntities(super.list(queryWrapper));
    }
}
