package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CustomLabelCodeRuleDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.CustomConverter;
import cn.com.pinai.center.converter.CustomLabelCodeRuleConverter;
import cn.com.pinai.center.mapper.CustomLabelCodeRuleMapper;
import cn.com.pinai.center.mapper.CustomMapper;
import cn.com.pinai.center.repository.CustomLabelCodeRuleRepository;
import cn.com.pinai.center.repository.CustomRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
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
public class CustomLabelCodeRuleRepositoryImpl
        extends ServiceImpl<CustomLabelCodeRuleMapper, CustomLabelCodeRuleDO>
        implements CustomLabelCodeRuleRepository {

    @Resource
    private CustomLabelCodeRuleConverter customLabelCodeRuleConverter;

    @Resource
    private CustomLabelCodeRuleMapper customLabelCodeRuleMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(CustomLabelCodeRuleEntity CustomLabelCodeRuleEntity) {
        CustomLabelCodeRuleDO CustomLabelCodeRuleDO = customLabelCodeRuleConverter.entityToDo(CustomLabelCodeRuleEntity);
        super.save(CustomLabelCodeRuleDO);
    }

    @Override
    public PageResult<CustomLabelCodeRuleEntity> pageQuery(CustomLabelCodeRuleQueryEntity CustomLabelCodeRuleQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CustomLabelCodeRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(CustomLabelCodeRuleQueryEntity);
        queryWrapper.orderByDesc(CustomLabelCodeRuleDO::getCreateTime);
        Page<CustomLabelCodeRuleDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<CustomLabelCodeRuleDO> pageResult = super.page(page, queryWrapper);
        return customLabelCodeRuleConverter.pageDoToPageEntity(pageResult);
    }


    @Override
    public CustomLabelCodeRuleEntity getOneByCustomLabelCode(String customLabelCode) {
        LambdaQueryWrapper<CustomLabelCodeRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomLabelCodeRuleDO::getCustomCode, customLabelCode);
        return customLabelCodeRuleConverter.doToEntity(super.getOne(queryWrapper));
    }


    @Override
    public void delete(String customLabelCode) {
        LambdaQueryWrapper<CustomLabelCodeRuleDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomLabelCodeRuleDO::getCustomCode, customLabelCode);
        super.remove(queryWrapper);
    }



    @Override
    public boolean edit(CustomLabelCodeRuleEntity CustomLabelCodeRuleEntity) {
        LambdaUpdateWrapper<CustomLabelCodeRuleDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomLabelCodeRuleDO::getCustomCode, CustomLabelCodeRuleEntity.getCustomCode());
        updateWrapper.set(CustomLabelCodeRuleDO::getIntervalSymbol, CustomLabelCodeRuleEntity.getIntervalSymbol());
        updateWrapper.set(CustomLabelCodeRuleDO::getCustomCodePosition, CustomLabelCodeRuleEntity.getCustomCodePosition());
        updateWrapper.set(CustomLabelCodeRuleDO::getCustomCodeIsNeedSubstr, CustomLabelCodeRuleEntity.getCustomCodeIsNeedSubstr());
        updateWrapper.set(CustomLabelCodeRuleDO::getCustomCodeSubstrPosition, CustomLabelCodeRuleEntity.getCustomCodeSubstrPosition());
        updateWrapper.set(CustomLabelCodeRuleDO::getCountPosition, CustomLabelCodeRuleEntity.getCountPosition());
        updateWrapper.set(CustomLabelCodeRuleDO::getCountIsNeedSubstr, CustomLabelCodeRuleEntity.getCountIsNeedSubstr());
        updateWrapper.set(CustomLabelCodeRuleDO::getCountSubstrPosition, CustomLabelCodeRuleEntity.getCountSubstrPosition());
        return super.update(new CustomLabelCodeRuleDO(), updateWrapper);
    }
}
