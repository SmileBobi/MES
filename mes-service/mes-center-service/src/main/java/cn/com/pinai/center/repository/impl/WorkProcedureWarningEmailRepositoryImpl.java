package cn.com.pinai.center.repository.impl;


import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningEmailDo;
import cn.com.pinai.center.bean.entity.*;

import cn.com.pinai.center.converter.WorkProcedureWarningEmailConverter;
import cn.com.pinai.center.mapper.WorkProcedureWarningEmailMapper;
import cn.com.pinai.center.repository.WorkProcedureWarningEmailRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class WorkProcedureWarningEmailRepositoryImpl extends ServiceImpl<WorkProcedureWarningEmailMapper, WorkProcedureWarningEmailDo> implements WorkProcedureWarningEmailRepository {

    @Resource
    private WorkProcedureWarningEmailConverter workProcedureWarningEmailConverter;

    @Resource
    private WorkProcedureWarningEmailMapper workProcedureWarningEmailMapper;


    @Override
    public WorkProcedureWarningEmailEntity getByEmail(String email) {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureWarningEmailDo::getEmail, email);
        return workProcedureWarningEmailConverter.doToEntity(workProcedureWarningEmailMapper.selectOne(queryWrapper));
    }

    @Override
    public WorkProcedureWarningEmailEntity getByEmailAndType(String email,String type) {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureWarningEmailDo::getEmail, email);
        queryWrapper.eq(WorkProcedureWarningEmailDo::getType, type);
        return workProcedureWarningEmailConverter.doToEntity(workProcedureWarningEmailMapper.selectOne(queryWrapper));
    }

    @Override
    public WorkProcedureWarningEmailEntity getByEmailAndTypeAndUser(String email,String type,String user) {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureWarningEmailDo::getEmail, email);
        queryWrapper.eq(WorkProcedureWarningEmailDo::getType, type);
        queryWrapper.eq(WorkProcedureWarningEmailDo::getEmailUser, user);
        return workProcedureWarningEmailConverter.doToEntity(workProcedureWarningEmailMapper.selectOne(queryWrapper));
    }

    @Override
    public WorkProcedureWarningEmailEntity getById(String id) {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(WorkProcedureWarningEmailDo::getId, id);
        return workProcedureWarningEmailConverter.doToEntity(workProcedureWarningEmailMapper.selectOne(queryWrapper));
    }

    @Override
    public boolean insertWorkProcedureWarningEmail(WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity) {
        WorkProcedureWarningEmailDo workProcedureWarningEmailDo = workProcedureWarningEmailConverter.entityToDo(workProcedureWarningEmailEntity);
        return super.save(workProcedureWarningEmailDo);
    }

    @Override
    public boolean updateWorkProcedureWarningEmail(WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity) {
        WorkProcedureWarningEmailDo workProcedureWarningEmailDo = workProcedureWarningEmailConverter.entityToDo(workProcedureWarningEmailEntity);
        workProcedureWarningEmailDo.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(workProcedureWarningEmailDo);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkProcedureWarningEmailDo::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<WorkProcedureWarningEmailEntity> workProcedureWarningEmailPageQuery(WorkProcedureWarningEmailQueryEntity workProcedureWarningEmailQueryEntity) {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> wrapper = MybatisQueryHelper.buildQueryWrapper(workProcedureWarningEmailQueryEntity);
        wrapper.orderByDesc(WorkProcedureWarningEmailDo::getCreateTime);
        Page<WorkProcedureWarningEmailDo> page = new Page<>(workProcedureWarningEmailQueryEntity.getPageIndex(), workProcedureWarningEmailQueryEntity.getPageSize());
        Page<WorkProcedureWarningEmailDo> pageResult = workProcedureWarningEmailMapper.selectPage(page, wrapper);
        return workProcedureWarningEmailConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<WorkProcedureWarningEmailEntity> queryAll() {
        LambdaQueryWrapper<WorkProcedureWarningEmailDo> wrapper = Wrappers.lambdaQuery();
        wrapper.orderByDesc(WorkProcedureWarningEmailDo::getCreateTime);
        return workProcedureWarningEmailConverter.dosToEntities(super.list(wrapper));
    }

}
