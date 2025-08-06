package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.InspectNormsDO;
import cn.com.pinai.center.bean.dataobject.ProcessConditionControlDO;
import cn.com.pinai.center.bean.entity.ProcessConditionControlEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlQueryEntity;
import cn.com.pinai.center.converter.ProcessConditionControlConverter;
import cn.com.pinai.center.mapper.ProcessConditionControlMapper;
import cn.com.pinai.center.repository.ProcessConditionControlRepository;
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
    * 制程条件管制 数据操作层
    * </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
@Repository
public class ProcessConditionControlRepositoryImpl extends ServiceImpl<ProcessConditionControlMapper, ProcessConditionControlDO> implements
ProcessConditionControlRepository {

    @Resource
    private ProcessConditionControlConverter processConditionControlConverter;

    @Override
    public boolean add(ProcessConditionControlEntity processConditionControlEntity) {
        ProcessConditionControlDO processConditionControlDO = processConditionControlConverter.entityToDo
(processConditionControlEntity);
        return super.save(processConditionControlDO);
    }

    @Override
    public boolean edit(ProcessConditionControlEntity processConditionControlEntity) {
        LambdaUpdateWrapper<ProcessConditionControlDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProcessConditionControlDO::getId,processConditionControlEntity.getId());
        updateWrapper.set(ProcessConditionControlDO::getWorkProcedureName,processConditionControlEntity.getWorkProcedureName());
        updateWrapper.set(ProcessConditionControlDO::getSpecificationValue,processConditionControlEntity.getSpecificationValue());
        updateWrapper.set(ProcessConditionControlDO::getTolerance,processConditionControlEntity.getTolerance());
        updateWrapper.set(ProcessConditionControlDO::getDescription,processConditionControlEntity.getDescription());
        return super.update(new ProcessConditionControlDO(), updateWrapper);
    }

    @Override
    public PageResult<ProcessConditionControlEntity> pageQuery(ProcessConditionControlQueryEntity processConditionControlQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProcessConditionControlDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processConditionControlQueryEntity);
        Page<ProcessConditionControlDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return processConditionControlConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProcessConditionControlEntity> list(ProcessConditionControlQueryEntity processConditionControlQueryEntity) {
        LambdaQueryWrapper<ProcessConditionControlDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processConditionControlQueryEntity);
        return processConditionControlConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean deleteById(Long id) {
        LambdaQueryWrapper<ProcessConditionControlDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProcessConditionControlDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public List<ProcessConditionControlEntity> queryAllCheckData(String materialCode, String workProcedureCode) {
        LambdaQueryWrapper<ProcessConditionControlDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProcessConditionControlDO::getMaterialCode, materialCode);
        queryWrapper.eq(ProcessConditionControlDO::getWorkProcedureCode,workProcedureCode);
        return processConditionControlConverter.dosToEntities(super.list(queryWrapper));
    }
}