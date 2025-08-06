package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningConfigEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.WorkProcedureWarningConfigConverter;
import cn.com.pinai.center.converter.WorkProcedureWarningEmailConverter;
import cn.com.pinai.center.repository.WorkProcedureWarningConfigRepository;
import cn.com.pinai.center.repository.WorkProcedureWarningEmailRepository;
import cn.com.pinai.center.service.WorkProcedureWarningConfigService;
import cn.com.pinai.center.service.WorkProcedureWarningEmailService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningConfigOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningEmailOutInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 预警配置信息管理impl
 *
 * @author junhe
 * @date 2024/05/27 9:36
 */
@Service
@Slf4j
public class WorkProcedureWarningConfigImpl implements WorkProcedureWarningConfigService {

    @Resource
    private WorkProcedureWarningConfigConverter workProcedureWarningConfigConverter;

    @Resource
    private WorkProcedureWarningConfigRepository workProcedureWarningConfigRepository;



    @Override
    public WorkProcedureWarningConfigOutInfo addWorkProcedureWarningConfig(WorkProcedureWarningConfigAddReq workProcedureWarningConfigAddReq) {
        WorkProcedureWarningConfigEntity workProcedureWarningConfigEntity = workProcedureWarningConfigConverter.workProcedureWarningConfigAddReqToEntity(workProcedureWarningConfigAddReq);
        workProcedureWarningConfigRepository.insertWorkProcedureWarningConfig(workProcedureWarningConfigEntity);
        return workProcedureWarningConfigConverter.entityToOut(workProcedureWarningConfigEntity);
    }

    @Override
    public WorkProcedureWarningConfigOutInfo updateWorkProcedureWarningConfig(WorkProcedureWarningConfigUpdateReq workProcedureWarningConfigUpdateReq) {
        WorkProcedureWarningConfigEntity workProcedureWarningConfigEntity = workProcedureWarningConfigConverter.workProcedureWarningConfigUpdateReqToEntity(workProcedureWarningConfigUpdateReq);
        workProcedureWarningConfigRepository.updateWorkProcedureWarningConfig(workProcedureWarningConfigEntity);
        return workProcedureWarningConfigConverter.entityToOut(workProcedureWarningConfigEntity);
    }

    @Override
    public List<WorkProcedureWarningConfigOutInfo> queryAll(){
        return workProcedureWarningConfigConverter.entitiesToOutList(workProcedureWarningConfigRepository.queryAll());
    }


}
