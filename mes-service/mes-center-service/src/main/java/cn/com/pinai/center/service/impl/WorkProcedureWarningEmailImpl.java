package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailUpdateReq;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.WorkProcedureWarningEmailConverter;
import cn.com.pinai.center.repository.WorkProcedureWarningEmailRepository;
import cn.com.pinai.center.service.WorkProcedureWarningEmailService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.WorkProcedureWarningEmailOutInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 预警邮箱管理impl
 *
 * @author junhe
 * @date 2024/05/27 9:36
 */
@Service
@Slf4j
public class WorkProcedureWarningEmailImpl implements WorkProcedureWarningEmailService {

    @Resource
    private WorkProcedureWarningEmailConverter workProcedureWarningEmailConverter;

    @Resource
    private WorkProcedureWarningEmailRepository workProcedureWarningEmailRepository;



    @Override
    public WorkProcedureWarningEmailOutInfo addWorkProcedureWarningEmail(WorkProcedureWarningEmailAddReq workProcedureWarningEmailAddReq) {
        WorkProcedureWarningEmailEntity workProcedureWarningEmail = workProcedureWarningEmailRepository.getByEmailAndType(workProcedureWarningEmailAddReq.getEmail(),workProcedureWarningEmailAddReq.getType());
        Assert.isNull(workProcedureWarningEmail, BasicDataResponseCode.EMAIL_EXIST,workProcedureWarningEmailAddReq.getEmail());
        WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity = workProcedureWarningEmailConverter.workProcedureWarningEmailAddReqToEntity(workProcedureWarningEmailAddReq);
        workProcedureWarningEmailRepository.insertWorkProcedureWarningEmail(workProcedureWarningEmailEntity);
        return workProcedureWarningEmailConverter.entityToOut(workProcedureWarningEmailEntity);
    }

    @Override
    public WorkProcedureWarningEmailOutInfo updateWorkProcedureWarningEmail(WorkProcedureWarningEmailUpdateReq workProcedureWarningEmailUpdateReq) {
        WorkProcedureWarningEmailEntity workProcedureWarningEmail = workProcedureWarningEmailRepository.getByEmailAndTypeAndUser(workProcedureWarningEmailUpdateReq.getEmail(),workProcedureWarningEmailUpdateReq.getType(),workProcedureWarningEmailUpdateReq.getEmailUser());
        Assert.isNull(workProcedureWarningEmail, BasicDataResponseCode.EMAIL_EXIST,workProcedureWarningEmailUpdateReq.getEmail());
        WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity = workProcedureWarningEmailConverter.workProcedureWarningEmailUpdateReqToEntity(workProcedureWarningEmailUpdateReq);
        workProcedureWarningEmailRepository.updateWorkProcedureWarningEmail(workProcedureWarningEmailEntity);
        return workProcedureWarningEmailConverter.entityToOut(workProcedureWarningEmailEntity);
    }

    @Override
    public void delete(String id) {
        WorkProcedureWarningEmailEntity entity = workProcedureWarningEmailRepository.getById(id);
        Assert.notNull(entity, BasicDataResponseCode.EMAIL_NO_EXIST);
        workProcedureWarningEmailRepository.delete(id);
    }

    @Override
    public PageResult<WorkProcedureWarningEmailOutInfo> workProcedureWarningEmailQuery(WorkProcedureWarningEmailQueryReq workProcedureWarningEmailQueryReq) {
        WorkProcedureWarningEmailQueryEntity workProcedureWarningEmailQueryEntity = workProcedureWarningEmailConverter.reqToWorkProcedureWarningEmailQueryEntity(workProcedureWarningEmailQueryReq);
        PageResult<WorkProcedureWarningEmailEntity> pageResult = workProcedureWarningEmailRepository.workProcedureWarningEmailPageQuery(workProcedureWarningEmailQueryEntity);
        InjectRelation.inject(pageResult);
        return workProcedureWarningEmailConverter.pageEntityToPageOut(pageResult);
    }
}
