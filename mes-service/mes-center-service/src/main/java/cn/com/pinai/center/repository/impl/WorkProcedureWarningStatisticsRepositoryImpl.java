package cn.com.pinai.center.repository.impl;


import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.WeldReworkDO;
import cn.com.pinai.center.bean.dataobject.WorkProcedureDo;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningStatisticsDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.WorkProcedureWarningStatisticsConverter;
import cn.com.pinai.center.mapper.WorkProcedureWarningStatisticsMapper;
import cn.com.pinai.center.repository.WorkProcedureWarningStatisticsRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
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
public class WorkProcedureWarningStatisticsRepositoryImpl extends ServiceImpl<WorkProcedureWarningStatisticsMapper, WorkProcedureWarningStatisticsDo> implements WorkProcedureWarningStatisticsRepository {

    @Resource
    private WorkProcedureWarningStatisticsConverter workProcedureWarningStatisticsConverter;

    @Resource
    private WorkProcedureWarningStatisticsMapper workProcedureWarningStatisticsMapper;


    @Override
    public PageResult<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsPageQuery(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<WorkProcedureWarningStatisticsDo> queryWrapper = MybatisQueryHelper.buildQueryWrapper(workProcedureWarningStatisticsQueryEntity);
        queryWrapper.orderByDesc(WorkProcedureWarningStatisticsDo::getCreateTime);
        Page<WorkProcedureWarningStatisticsDo> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return workProcedureWarningStatisticsConverter.pageDoToPageEntity(super.page(page, queryWrapper));

    }

    @Override
    public List<WorkProcedureWarningStatisticsEntity> queryList(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity,
                                            PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<WorkProcedureWarningStatisticsDo> queryWrapper = MybatisQueryHelper.buildQueryWrapper(workProcedureWarningStatisticsQueryEntity);
        queryWrapper.orderByDesc(WorkProcedureWarningStatisticsDo::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return workProcedureWarningStatisticsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean insertWorkProcedureWarningStatistics(WorkProcedureWarningStatisticsEntity workProcedureWarningStatisticsEntity) {
        WorkProcedureWarningStatisticsDo workProcedureWarningStatisticsDo = workProcedureWarningStatisticsConverter.entityToDo(workProcedureWarningStatisticsEntity);
        return super.save(workProcedureWarningStatisticsDo);
    }


    @Override
    public List<WorkProcedureWarningStatisticsEntity> list(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity) {
        LambdaQueryWrapper<WorkProcedureWarningStatisticsDo> queryWrapper = MybatisQueryHelper.buildQueryWrapper(workProcedureWarningStatisticsQueryEntity);
        queryWrapper.orderByDesc(WorkProcedureWarningStatisticsDo::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return workProcedureWarningStatisticsConverter.dosToEntities(super.list(queryWrapper));
    }


}
