package cn.com.pinai.center.repository.impl;


import cn.com.pinai.center.bean.dataobject.WeldReworkDO;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningDayStatisticsDo;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningStatisticsDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.WorkProcedureWarningDayStatisticsConverter;
import cn.com.pinai.center.converter.WorkProcedureWarningStatisticsConverter;
import cn.com.pinai.center.mapper.WorkProcedureMapper;
import cn.com.pinai.center.mapper.WorkProcedureWarningDayStatisticsMapper;
import cn.com.pinai.center.mapper.WorkProcedureWarningStatisticsMapper;
import cn.com.pinai.center.repository.WorkProcedureWarningDayStatisticsRepository;
import cn.com.pinai.center.repository.WorkProcedureWarningStatisticsRepository;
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

@Repository
public class WorkProcedureWarningDayStatisticsRepositoryImpl extends ServiceImpl<WorkProcedureWarningDayStatisticsMapper, WorkProcedureWarningDayStatisticsDo> implements WorkProcedureWarningDayStatisticsRepository {

    @Resource
    private WorkProcedureWarningDayStatisticsConverter workProcedureWarningDayStatisticsConverter;


    @Resource
    private WorkProcedureWarningDayStatisticsMapper workProcedureWarningDayStatisticsMapper;

    @Override
    public boolean insertWorkProcedureWarningDayStatistics(WorkProcedureWarningDayStatisticsEntity workProcedureWarningDayStatisticsEntity) {
        WorkProcedureWarningDayStatisticsDo workProcedureWarningDayStatisticsDo = workProcedureWarningDayStatisticsConverter.entityToDo(workProcedureWarningDayStatisticsEntity);
        return super.save(workProcedureWarningDayStatisticsDo);
    }

    @Override
    public List<WorkProcedureWarningDayStatisticsEntity> list(WorkProcedureWarningDayStatisticsQueryEntity workProcedureWarningDayStatisticsQueryEntity) {
        LambdaQueryWrapper<WorkProcedureWarningDayStatisticsDo> queryWrapper = MybatisQueryHelper.buildQueryWrapper(workProcedureWarningDayStatisticsQueryEntity);
        queryWrapper.orderByDesc(WorkProcedureWarningDayStatisticsDo::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return workProcedureWarningDayStatisticsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean edit(WorkProcedureWarningDayStatisticsEntity workProcedureWarningDayStatisticsEntity) {
        LambdaUpdateWrapper<WorkProcedureWarningDayStatisticsDo> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(WorkProcedureWarningDayStatisticsDo::getId, workProcedureWarningDayStatisticsEntity.getId());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getCode, workProcedureWarningDayStatisticsEntity.getCode());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getName, workProcedureWarningDayStatisticsEntity.getName());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getMachineName, workProcedureWarningDayStatisticsEntity.getMachineName());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getMachineCode, workProcedureWarningDayStatisticsEntity.getMachineCode());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getWarningCount, workProcedureWarningDayStatisticsEntity.getWarningCount());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getWarningNgValue, workProcedureWarningDayStatisticsEntity.getWarningNgValue());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getNgNumber, workProcedureWarningDayStatisticsEntity.getNgNumber());
        updateWrapper.set(WorkProcedureWarningDayStatisticsDo::getOkNumber, workProcedureWarningDayStatisticsEntity.getOkNumber());
        return super.update(updateWrapper);
    }

    @Override
    public boolean delByID(Long id) {
        return workProcedureWarningDayStatisticsMapper.deleteById(id) >= 0;
    }
}
