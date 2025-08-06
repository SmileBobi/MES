package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ExaminationScopeDO;
import cn.com.pinai.center.bean.entity.ExaminationScopeEntity;
import cn.com.pinai.center.bean.entity.ExaminationScopeQueryEntity;
import cn.com.pinai.center.converter.ExaminationScopeConverter;
import cn.com.pinai.center.mapper.ExaminationScopeMapper;
import cn.com.pinai.center.repository.ExaminationScopeRepository;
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
public class ExaminationScopeRepositoryImpl extends ServiceImpl<ExaminationScopeMapper, ExaminationScopeDO> implements ExaminationScopeRepository {

    @Resource
    private ExaminationScopeConverter converter;

    @Resource
    private ExaminationScopeMapper mapper;

    @Override
    public boolean add(ExaminationScopeEntity entity) {
        ExaminationScopeDO entityToDoO = converter.entityToDo(entity);
        return super.save(entityToDoO);
    }

    @Override
    public PageResult<ExaminationScopeEntity> pageQuery(ExaminationScopeQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(ExaminationScopeDO::getCreateTime);
        Page<ExaminationScopeDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<ExaminationScopeDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExaminationScopeDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(ExaminationScopeEntity entity) {
        LambdaUpdateWrapper<ExaminationScopeDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExaminationScopeDO::getScopeId, entity.getScopeId());
        updateWrapper.set(ExaminationScopeDO::getScopeName, entity.getScopeName());
        updateWrapper.set(ExaminationScopeDO::getMachineTypeName, entity.getMachineTypeName());
        updateWrapper.set(ExaminationScopeDO::getUpdateTime, new Date());
        updateWrapper.set(ExaminationScopeDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExaminationScopeDO(), updateWrapper);
    }

    @Override
    public ExaminationScopeEntity getScopeByScopeId(String scopeId) {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExaminationScopeDO::getScopeId, scopeId);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExaminationScopeEntity getOneByScopeNameAndMachineTypeName(String scopeName, String machineTypeName) {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExaminationScopeDO::getScopeName, scopeName);
        queryWrapper.eq(ExaminationScopeDO::getMachineTypeName, machineTypeName);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExaminationScopeEntity ByScopeNameAndMachineTypeNameExcludeId(String scopeName, String machineTypeName, String scopeId) {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExaminationScopeDO::getScopeName, scopeName);
        queryWrapper.eq(ExaminationScopeDO::getMachineTypeName, machineTypeName);
        queryWrapper.ne(ExaminationScopeDO::getScopeId, scopeId);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ExaminationScopeEntity> listAll() {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByAsc(ExaminationScopeDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<ExaminationScopeEntity> listAllByMachineTypeName(String machineTypeName) {
        LambdaQueryWrapper<ExaminationScopeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExaminationScopeDO::getMachineTypeName, machineTypeName);
        queryWrapper.orderByAsc(ExaminationScopeDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }
}
