package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.dataobject.VerifyRuleDO;
import cn.com.pinai.center.bean.entity.VerifyRuleEntity;
import cn.com.pinai.center.bean.entity.VerifyRuleQueryEntity;
import cn.com.pinai.center.converter.VerifyRuleConverter;
import cn.com.pinai.center.mapper.VerifyRuleMapper;
import cn.com.pinai.center.repository.VerifyRuleRepository;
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

/**
* <p>
    * 序列号编码规则表 数据操作层
    * </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
@Repository
public class VerifyRuleRepositoryImpl extends ServiceImpl<VerifyRuleMapper, VerifyRuleDO> implements
VerifyRuleRepository {

    @Resource
    private VerifyRuleConverter verifyRuleConverter;

    @Override
    public boolean add(VerifyRuleEntity verifyRuleEntity) {
        VerifyRuleDO verifyRuleDO = verifyRuleConverter.entityToDo
(verifyRuleEntity);
        return super.save(verifyRuleDO);
    }

    @Override
    public boolean edit(VerifyRuleEntity verifyRuleEntity) {
        LambdaUpdateWrapper<VerifyRuleDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(VerifyRuleDO::getId,verifyRuleEntity.getId());
        updateWrapper.set(VerifyRuleDO::getType,verifyRuleEntity.getId());
        updateWrapper.set(VerifyRuleDO::getFlag,verifyRuleEntity.getFlag());
        updateWrapper.set(VerifyRuleDO::getSubscript,verifyRuleEntity.getSubscript());
        return super.update(new VerifyRuleDO(), updateWrapper);
    }

    @Override
    public PageResult<VerifyRuleEntity> pageQuery(VerifyRuleQueryEntity verifyRuleQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<VerifyRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(verifyRuleQueryEntity);
        queryWrapper.orderByDesc(VerifyRuleDO::getCreateTime);
        Page<VerifyRuleDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return verifyRuleConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<VerifyRuleEntity> list(VerifyRuleQueryEntity verifyRuleQueryEntity) {
        LambdaQueryWrapper<VerifyRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(verifyRuleQueryEntity);
        return verifyRuleConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public VerifyRuleEntity getByType(String type) {
        LambdaQueryWrapper<VerifyRuleDO> queryWrapper = Wrappers.lambdaQuery(new VerifyRuleDO());
        queryWrapper.eq(VerifyRuleDO::getType, type);
        return verifyRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public Boolean delById(Long id) {
        return super.removeById(id);
    }

    @Override
    public List<VerifyRuleEntity> getAllList() {
        LambdaQueryWrapper<VerifyRuleDO> queryWrapper = Wrappers.lambdaQuery(new VerifyRuleDO());
        return verifyRuleConverter.dosToEntities(super.list(queryWrapper));
    }
}