package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.WorkProcedureDo;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureImportEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureQueryEntity;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.WarningWorkProcedureType;
import cn.com.pinai.center.converter.WorkProcedureConverter;
import cn.com.pinai.center.mapper.WorkProcedureMapper;
import cn.com.pinai.center.repository.WorkProcedureRepository;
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
import java.util.List;

@Repository
public class WorkProcedureRepositoryImpl extends ServiceImpl<WorkProcedureMapper, WorkProcedureDo> implements WorkProcedureRepository {

    @Resource
    private WorkProcedureConverter workProcedureConverter;

    @Resource
    private WorkProcedureMapper workProcedureMapper;

    @Override
    public PageResult<WorkProcedureEntity> workProcedurePageQuery(WorkProcedureQueryEntity workProcedureQueryEntity) {
        LambdaQueryWrapper<WorkProcedureDo> wrapper = MybatisQueryHelper.buildQueryWrapper(workProcedureQueryEntity);
        wrapper.orderByDesc(WorkProcedureDo::getCode);
        Page<WorkProcedureDo> page = new Page<>(workProcedureQueryEntity.getPageIndex(), workProcedureQueryEntity.getPageSize());
        Page<WorkProcedureDo> pageResult = workProcedureMapper.selectPage(page, wrapper);
        return workProcedureConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public WorkProcedureEntity getByName(String name) {
        LambdaQueryWrapper<WorkProcedureDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureDo::getName, name);
        return workProcedureConverter.doToEntity(workProcedureMapper.selectOne(queryWrapper));
    }

    @Override
    public WorkProcedureEntity getByCode(String code) {
        LambdaQueryWrapper<WorkProcedureDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureDo::getCode, code);
        return workProcedureConverter.doToEntity(workProcedureMapper.selectOne(queryWrapper));
    }

    @Override
    public boolean insertWorkProcedure(WorkProcedureEntity workProcedureEntity) {
        WorkProcedureDo workProcedureDo = workProcedureConverter.entityToDo(workProcedureEntity);
        return super.save(workProcedureDo);
    }

    @Override
    public boolean updateWorkProcedure(WorkProcedureEntity workProcedureEntity) {
        WorkProcedureDo workProcedureDo = workProcedureConverter.entityToDo(workProcedureEntity);
        workProcedureDo.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(workProcedureDo);
    }

    @Override
    public List<WorkProcedureEntity> workProcedureQueryAll() {
        LambdaQueryWrapper<WorkProcedureDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureDo::getStatus, CheckStatusType.CHECKED);
        return workProcedureConverter.dosToEntities(workProcedureMapper.selectList(queryWrapper));
    }

    @Override
    public List<WorkProcedureEntity> workProcedureWarningQueryAll() {
        LambdaQueryWrapper<WorkProcedureDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureDo::getStatus, CheckStatusType.CHECKED);
        queryWrapper.eq(WorkProcedureDo::getWarningProcedure, WarningWorkProcedureType.OK);
        return workProcedureConverter.dosToEntities(workProcedureMapper.selectList(queryWrapper));
    }

    @Override
    public WorkProcedureEntity getById(Long id) {
        return workProcedureConverter.doToEntity(workProcedureMapper.selectById(id));
    }

    @Override
    public boolean delWorkProcedure(Long id) {
        return workProcedureMapper.deleteById(id) >= 0;
    }

    @Override
    public boolean edit(WorkProcedureImportEntity entity) {
        WorkProcedureDo workProcedureDo = workProcedureConverter.entityToDo(entity);
        LambdaUpdateWrapper<WorkProcedureDo> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(WorkProcedureDo::getCode, workProcedureDo.getCode());
        updateWrapper.set(WorkProcedureDo::getName, workProcedureDo.getName());
        return super.update(updateWrapper);
    }

    @Override
    public boolean add(WorkProcedureImportEntity entity) {
        WorkProcedureDo workProcedureDo = workProcedureConverter.entityToDo(entity);
        workProcedureDo.setStatus(CheckStatusType.NO_CHECK);
        return workProcedureMapper.insert(workProcedureDo) >= 0;
    }

    @Override
    public List<WorkProcedureEntity> batchQueryEntity(List<String> codes) {
        LambdaQueryWrapper<WorkProcedureDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.in(WorkProcedureDo::getCode, codes);
        return workProcedureConverter.dosToEntities(this.list(queryWrapper));
    }

    @Override
    public List<WorkProcedureEntity> queryByMaterialCode(String materialCode){
        return workProcedureConverter.dosToEntities(workProcedureMapper.queryByMaterialCode(materialCode));
    }
}
