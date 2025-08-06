package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.SizeControlRuleDO;
import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleQueryEntity;
import cn.com.pinai.center.converter.SizeControlRuleConverter;
import cn.com.pinai.center.mapper.SizeControlRuleMapper;
import cn.com.pinai.center.repository.SizeControlRuleRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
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
public class SizeControlRuleRepositoryImpl extends ServiceImpl<SizeControlRuleMapper, SizeControlRuleDO> implements SizeControlRuleRepository {

    @Resource
    private SizeControlRuleConverter sizeControlRuleConverter;

    @Resource
    private SizeControlRuleMapper sizeControlRuleMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(SizeControlRuleEntity sizeControlRuleEntity) {
        SizeControlRuleDO sizeControlRuleDO = sizeControlRuleConverter.entityToDo(sizeControlRuleEntity);
        return super.save(sizeControlRuleDO);
    }

    @Override
    public PageResult<SizeControlRuleEntity> pageQuery(SizeControlRuleQueryEntity sizeControlRuleQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<SizeControlRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(sizeControlRuleQueryEntity);
        queryWrapper.orderByDesc(SizeControlRuleDO::getCreateTime);
        Page<SizeControlRuleDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<SizeControlRuleDO> pageResult = super.page(page, queryWrapper);
        return sizeControlRuleConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public SizeControlRuleEntity getOne(String materialCode, String produceCode, String standard) {
        LambdaQueryWrapper<SizeControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(SizeControlRuleDO::getProduceCode, produceCode);
        queryWrapper.eq(SizeControlRuleDO::getStandard, standard);
        return sizeControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public SizeControlRuleEntity getOneByProduce(String materialCode, String produce, String standard) {
        LambdaQueryWrapper<SizeControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(SizeControlRuleDO::getProduce, produce);
        queryWrapper.eq(SizeControlRuleDO::getStandard, standard);
        return sizeControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public SizeControlRuleEntity getOneExcludingId(String materialCode, String produceCode, String standard, Long id) {
        LambdaQueryWrapper<SizeControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.ne(SizeControlRuleDO::getId, id);
        queryWrapper.eq(SizeControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(SizeControlRuleDO::getProduceCode, produceCode);
        queryWrapper.eq(SizeControlRuleDO::getStandard, standard);
        return sizeControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<SizeControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeControlRuleDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(SizeControlRuleEntity sizeControlRuleEntity) {
        LambdaUpdateWrapper<SizeControlRuleDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(SizeControlRuleDO::getId, sizeControlRuleEntity.getId());
        updateWrapper.set(SizeControlRuleDO::getStandard, sizeControlRuleEntity.getStandard());
        updateWrapper.set(SizeControlRuleDO::getProduce, sizeControlRuleEntity.getProduce());
        updateWrapper.set(SizeControlRuleDO::getProduceCode, sizeControlRuleEntity.getProduceCode());
        updateWrapper.set(SizeControlRuleDO::getNorms, sizeControlRuleEntity.getNorms());
        updateWrapper.set(SizeControlRuleDO::getNormsLowerLimit, sizeControlRuleEntity.getNormsLowerLimit());
        updateWrapper.set(SizeControlRuleDO::getNormsCore, sizeControlRuleEntity.getNormsCore());
        updateWrapper.set(SizeControlRuleDO::getNormsUpperLimit, sizeControlRuleEntity.getNormsUpperLimit());
        updateWrapper.set(SizeControlRuleDO::getProductionUnit, sizeControlRuleEntity.getProductionUnit());
        updateWrapper.set(SizeControlRuleDO::getMachineNumber, sizeControlRuleEntity.getMachineNumber());
        updateWrapper.set(SizeControlRuleDO::getInspector, sizeControlRuleEntity.getInspector());
        updateWrapper.set(SizeControlRuleDO::getSamplingQuantity, sizeControlRuleEntity.getSamplingQuantity());
        updateWrapper.set(SizeControlRuleDO::getUpdateTime, new Date());
        updateWrapper.set(SizeControlRuleDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new SizeControlRuleDO(), updateWrapper);
    }

    @Override
    public List<SizeControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode) {
        LambdaQueryWrapper<SizeControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(SizeControlRuleDO::getProduceCode, produceCode);
        queryWrapper.orderByAsc(SizeControlRuleDO::getId);
        return sizeControlRuleConverter.dosToEntities(super.list(queryWrapper));
    }
}
