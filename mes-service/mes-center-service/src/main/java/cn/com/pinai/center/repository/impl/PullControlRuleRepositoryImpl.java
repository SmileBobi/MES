package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PullControlRuleDO;
import cn.com.pinai.center.bean.dataobject.SizeControlRuleDO;
import cn.com.pinai.center.bean.entity.PullControlRuleEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleQueryEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.converter.PullControlRuleConverter;
import cn.com.pinai.center.mapper.PullControlRuleMapper;
import cn.com.pinai.center.repository.PullControlRuleRepository;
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
public class PullControlRuleRepositoryImpl extends ServiceImpl<PullControlRuleMapper, PullControlRuleDO> implements PullControlRuleRepository {

    @Resource
    private PullControlRuleConverter pullControlRuleConverter;

    @Resource
    private PullControlRuleMapper pullControlRuleMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(PullControlRuleEntity pullControlRuleEntity) {
        PullControlRuleDO pullControlRuleDO = pullControlRuleConverter.entityToDo(pullControlRuleEntity);
        return super.save(pullControlRuleDO);
    }

    @Override
    public PageResult<PullControlRuleEntity> pageQuery(PullControlRuleQueryEntity pullControlRuleQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PullControlRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(pullControlRuleQueryEntity);
        queryWrapper.orderByDesc(PullControlRuleDO::getCreateTime);
        Page<PullControlRuleDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<PullControlRuleDO> pageResult = super.page(page, queryWrapper);
        return pullControlRuleConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public PullControlRuleEntity getOne(String materialCode, String produceCode, String standardName) {
        LambdaQueryWrapper<PullControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(PullControlRuleDO::getProduceCode, produceCode);
        queryWrapper.eq(PullControlRuleDO::getStandardName, standardName);
        return pullControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public PullControlRuleEntity getOneByProduce(String materialCode, String produce, String standard,String standardName) {
        LambdaQueryWrapper<PullControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(PullControlRuleDO::getProduce, produce);
        queryWrapper.eq(PullControlRuleDO::getStandard, standard);
        queryWrapper.eq(PullControlRuleDO::getStandardName, standardName);
        return pullControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public PullControlRuleEntity getOneExcludingId(String materialCode, String produceCode, String standardName, Long id) {
        LambdaQueryWrapper<PullControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.ne(PullControlRuleDO::getId, id);
        queryWrapper.eq(PullControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(PullControlRuleDO::getProduceCode, produceCode);
        queryWrapper.eq(PullControlRuleDO::getStandardName, standardName);
        return pullControlRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<PullControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullControlRuleDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(PullControlRuleEntity pullControlRuleEntity) {
        LambdaUpdateWrapper<PullControlRuleDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PullControlRuleDO::getId, pullControlRuleEntity.getId());
        updateWrapper.set(PullControlRuleDO::getStandard, pullControlRuleEntity.getStandard());
        updateWrapper.set(PullControlRuleDO::getStandardName, pullControlRuleEntity.getStandardName());
        updateWrapper.set(PullControlRuleDO::getProduce, pullControlRuleEntity.getProduce());
        updateWrapper.set(PullControlRuleDO::getProduceCode, pullControlRuleEntity.getProduceCode());
        updateWrapper.set(PullControlRuleDO::getNorms, pullControlRuleEntity.getNorms());
        updateWrapper.set(PullControlRuleDO::getNormsLowerLimit, pullControlRuleEntity.getNormsLowerLimit());
        updateWrapper.set(PullControlRuleDO::getNormsCore, pullControlRuleEntity.getNormsCore());
        updateWrapper.set(PullControlRuleDO::getNormsUpperLimit, pullControlRuleEntity.getNormsUpperLimit());
        updateWrapper.set(PullControlRuleDO::getProductionUnit, pullControlRuleEntity.getProductionUnit());
        updateWrapper.set(PullControlRuleDO::getMachineNumber, pullControlRuleEntity.getMachineNumber());
        updateWrapper.set(PullControlRuleDO::getInspector, pullControlRuleEntity.getInspector());
        updateWrapper.set(PullControlRuleDO::getSamplingQuantity, pullControlRuleEntity.getSamplingQuantity());
        updateWrapper.set(PullControlRuleDO::getPointNumber, pullControlRuleEntity.getPointNumber());
        updateWrapper.set(PullControlRuleDO::getUpdateTime, new Date());
        updateWrapper.set(PullControlRuleDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new PullControlRuleDO(), updateWrapper);
    }

    @Override
    public List<PullControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode) {
        LambdaQueryWrapper<PullControlRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullControlRuleDO::getMaterialCode, materialCode);
        queryWrapper.eq(PullControlRuleDO::getProduceCode, produceCode);
        return pullControlRuleConverter.dosToEntities(super.list(queryWrapper));
    }
}
