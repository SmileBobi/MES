package cn.com.pinai.center.repository.impl;


import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningConfigDo;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningConfigEntity;
import cn.com.pinai.center.converter.WorkProcedureWarningConfigConverter;
import cn.com.pinai.center.mapper.WorkProcedureWarningConfigMapper;
import cn.com.pinai.center.repository.WorkProcedureWarningConfigRepository;
import cn.com.pinai.core.helper.TokenHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class WorkProcedureWarningConfigRepositoryImpl extends ServiceImpl<WorkProcedureWarningConfigMapper, WorkProcedureWarningConfigDo> implements WorkProcedureWarningConfigRepository {

    @Resource
    private WorkProcedureWarningConfigConverter workProcedureWarningConfigConverter;

    @Resource
    private WorkProcedureWarningConfigMapper workProcedureWarningConfigMapper;



    @Override
    public boolean insertWorkProcedureWarningConfig(WorkProcedureWarningConfigEntity workProcedureWarningConfigEntity) {
        WorkProcedureWarningConfigDo workProcedureWarningConfigDo = workProcedureWarningConfigConverter.entityToDo(workProcedureWarningConfigEntity);
        return super.save(workProcedureWarningConfigDo);
    }

    @Override
    public boolean updateWorkProcedureWarningConfig(WorkProcedureWarningConfigEntity workProcedureWarningConfigEntity) {
        WorkProcedureWarningConfigDo workProcedureWarningConfigDo = workProcedureWarningConfigConverter.entityToDo(workProcedureWarningConfigEntity);
        workProcedureWarningConfigDo.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(workProcedureWarningConfigDo);
    }

    @Override
    public List<WorkProcedureWarningConfigEntity> queryAll(){
        LambdaQueryWrapper<WorkProcedureWarningConfigDo> wrapper = Wrappers.lambdaQuery();
        wrapper.orderByDesc(WorkProcedureWarningConfigDo::getCreateTime);
        return workProcedureWarningConfigConverter.dosToEntities(super.list(wrapper));
    }


}
