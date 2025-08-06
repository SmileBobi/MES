package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.WorkProcedureAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureHandleReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureUpdateReq;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureImportEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.OperationType;
import cn.com.pinai.center.converter.WorkProcedureConverter;
import cn.com.pinai.center.repository.WorkProcedureRepository;
import cn.com.pinai.center.service.WorkProcedureServicel;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 工序管理impl
 *
 * @author sw
 * @date 2021/12/24 9:36
 */
@Service
@Slf4j
public class WorkProcedureServiceImpl implements WorkProcedureServicel {

    @Resource
    private WorkProcedureConverter workProcedureConverter;

    @Resource
    private WorkProcedureRepository workProcedureRepository;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public PageResult<WorkProcedureOutInfo> workProcedureQuery(WorkProcedureQueryReq workProcedureQueryReq) {
        WorkProcedureQueryEntity workProcedureQueryEntity = workProcedureConverter.reqToWorkProcedureQueryEntity(workProcedureQueryReq);
        PageResult<WorkProcedureEntity> pageResult = workProcedureRepository.workProcedurePageQuery(workProcedureQueryEntity);
        InjectRelation.inject(pageResult);
        return workProcedureConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public List<WorkProcedureOutInfo> workProcedureQueryAll() {
        return workProcedureConverter.entitiesToOutList(workProcedureRepository.workProcedureQueryAll());
    }

    @Override
    public List<WorkProcedureOutInfo> workProcedureWarningQueryAll() {
        return workProcedureConverter.entitiesToOutList(workProcedureRepository.workProcedureWarningQueryAll());
    }

    @Override
    public WorkProcedureOutInfo addWorkProcedure(WorkProcedureAddReq workProcedureAddReq) {
        WorkProcedureEntity workProcedure = workProcedureRepository.getByName(workProcedureAddReq.getName());
        Assert.isNull(workProcedure, BasicDataResponseCode.WORK_PROCEDURE_EXISTED);
        WorkProcedureEntity workProcedureEntity = workProcedureConverter.workProcedureAddReqToEntity(workProcedureAddReq);
        String workProcedureCode = idGenerator.generateWorkProcedureCode();
        workProcedureEntity.setCode(workProcedureCode);
        workProcedureEntity.setStatus(CheckStatusType.NO_CHECK);
        workProcedureRepository.insertWorkProcedure(workProcedureEntity);
        return workProcedureConverter.entityToOut(workProcedureEntity);
    }

    @Override
    public WorkProcedureOutInfo updateWorkProcedure(WorkProcedureUpdateReq workProcedureUpdateReq) {
        WorkProcedureEntity workProcedure = workProcedureRepository.getByName(workProcedureUpdateReq.getName());
        WorkProcedureEntity workProcedureEntity = workProcedureConverter.workProcedureUpdateReqToEntity(workProcedureUpdateReq);
        //工厂名称重复
        if (workProcedure != null) {
            if (!workProcedureUpdateReq.getId().equals(workProcedure.getId())) {
                throw new BusinessException(BasicDataResponseCode.WORK_PROCEDURE_EXISTED);
            }
        }
        workProcedureRepository.updateWorkProcedure(workProcedureEntity);
        return workProcedureConverter.entityToOut(workProcedureEntity);
    }

    @Override
    public HandleResultOutInfo handleWorkProcedure(WorkProcedureHandleReq workProcedureHandleReq) {
        HandleResultOutInfo handleResultOutInfo = new HandleResultOutInfo();
        int successTotal = 0;
        int failTotal = 0;
        Integer type = workProcedureHandleReq.getType();
        List<Long> ids = workProcedureHandleReq.getIds();
        List<HandleResultDto> handleResultDtos = new ArrayList<>();
        for (Long id : ids) {
            HandleResultDto handleResultDto = new HandleResultDto();
            WorkProcedureEntity workProcedureEntity = workProcedureRepository.getById(id);
            String code = workProcedureEntity.getCode();
            Integer status = workProcedureEntity.getStatus();
            //审核
            if (OperationType.CHECK.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.CHECK_OPERATION, code));
                //已审核
                if (CheckStatusType.CHECKED.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_CHECK, code, BatchHandleResultConstant.WORK_PROCEDURE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                workProcedureEntity.setStatus(OperationType.CHECK);
                workProcedureEntity.setCheckTime(new Date());
                workProcedureEntity.setCheckUser(TokenHelper.getUsername());
                boolean result = workProcedureRepository.updateWorkProcedure(workProcedureEntity);

                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_FAIL, code, BatchHandleResultConstant.WORK_PROCEDURE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_SUCCESS, code, BatchHandleResultConstant.WORK_PROCEDURE));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

            //反审核
            if (OperationType.DE_APPROVAL.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.DE_APPROVAL_OPERATION, code));
                //未审核
                if (CheckStatusType.NO_CHECK.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_DE_APPROVAL, code, BatchHandleResultConstant.WORK_PROCEDURE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }


                workProcedureEntity.setStatus(OperationType.DE_APPROVAL);
                boolean result = workProcedureRepository.updateWorkProcedure(workProcedureEntity);
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_FAIL, code, BatchHandleResultConstant.WORK_PROCEDURE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_SUCCESS, code, BatchHandleResultConstant.WORK_PROCEDURE));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

            //删除
            if (OperationType.DELETE.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.DELETE_OPERATION, code));
                //已审核
                if (CheckStatusType.CHECKED.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_CHECKED, code, BatchHandleResultConstant.WORK_PROCEDURE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                boolean result = workProcedureRepository.delWorkProcedure(workProcedureEntity.getId());
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_FAIL, code, BatchHandleResultConstant.WORK_PROCEDURE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_SUCCESS, code, BatchHandleResultConstant.WORK_PROCEDURE));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

        }

        handleResultOutInfo.setSuccessTotal(successTotal);
        handleResultOutInfo.setFailTotal(failTotal);
        handleResultOutInfo.setResult(handleResultDtos);
        return handleResultOutInfo;
    }

    @Override
    public Response importSave(WorkProcedureImportEntity entity) {
        Integer importType = entity.getImportType();
        WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(entity.getCode());

        //覆盖:存在原数据且未审核则直接修改、不可追加新数据
        if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
            if(ObjectUtil.isNotNull(workProcedureEntity)){
                if(CheckStatusType.CHECKED.equals(workProcedureEntity.getStatus())){
                    return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_SUCCESS, entity.getCode());
                }
                workProcedureRepository.edit(entity);
            }else{
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_FAIL, entity.getCode());
            }
        }

        //追加：存在原数据直接略过、不存在直接添加
        if (importType.equals(ImportTypeEnum.APPEND.getType())) {
            if(ObjectUtil.isNotNull(workProcedureEntity)){
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_IS_EXISTED, entity.getCode());
            }
            workProcedureRepository.add(entity);
        }
        return Response.OK_VOID;
    }

    @Override
    public WorkProcedureEntity detail(String procedureCode) {
        return workProcedureRepository.getByCode(procedureCode);
    }

    @Override
    public List<WorkProcedureOutInfo> queryByMaterialCode(String materialCode){
        return workProcedureConverter.entitiesToOutList(workProcedureRepository.queryByMaterialCode(materialCode));
    }
}
