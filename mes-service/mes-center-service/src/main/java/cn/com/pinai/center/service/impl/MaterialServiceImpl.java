package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.MaterialHandleReq;
import cn.com.pinai.center.bean.api.req.MaterialQueryReq;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialImportEntity;
import cn.com.pinai.center.bean.entity.MaterialQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.OperationType;
import cn.com.pinai.center.converter.MaterialConverter;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.service.MaterialServicel;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import cn.hutool.core.util.ObjectUtil;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 物料管理impl
 *
 * @author sw
 * @date 2021/12/24 9:34
 */
@Service
@Slf4j
public class MaterialServiceImpl implements MaterialServicel {
    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private MaterialConverter materialConverter;

    @Override
    public PageResult<MaterialOutInfo> materialQuery(MaterialQueryReq materialQueryReq) {
        MaterialQueryEntity materialQueryEntity = materialConverter.reqToMaterialQueryEntity(materialQueryReq);
        PageResult<MaterialEntity> pageResult = materialRepository.materialPageQuery(materialQueryEntity);
        InjectRelation.inject(pageResult);
        return materialConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public Boolean edit(MaterialEntity materialEntity) {
        return materialRepository.editMaterial(materialEntity);
    }

    @Override
    public Boolean removeMaterial(String materialCode) {
        return materialRepository.delete(materialCode);
    }

    @Override
    public HandleResultOutInfo handleMaterial(MaterialHandleReq materialHandleReq) {
        HandleResultOutInfo handleResultOutInfo = new HandleResultOutInfo();
        int successTotal = 0;
        int failTotal = 0;
        Integer type = materialHandleReq.getType();
        List<Long> ids = materialHandleReq.getIds();
        List<HandleResultDto> handleResultDtos = new ArrayList<>();
        for (Long id : ids) {
            HandleResultDto handleResultDto = new HandleResultDto();
            MaterialEntity materialEntity = materialRepository.getById(id);
            String code = materialEntity.getCode();
            Integer status = materialEntity.getBillState();
            //审核
            if (OperationType.CHECK.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.CHECK_OPERATION, code));
                //已审核
                if (CheckStatusType.CHECKED.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_CHECK, code));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                materialEntity.setBillState(OperationType.CHECK);
                materialEntity.setCheckTime(new Date());
                materialEntity.setCheckUser(TokenHelper.getUsername());
                boolean result = materialRepository.updateMaterial(materialEntity);

                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_FAIL, code, BatchHandleResultConstant.MATERIAL));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_SUCCESS, code, BatchHandleResultConstant.MATERIAL));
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
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_DE_APPROVAL, code));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                materialEntity.setBillState(OperationType.DE_APPROVAL);
                boolean result = materialRepository.updateMaterial(materialEntity);
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_FAIL, code, BatchHandleResultConstant.MATERIAL));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_SUCCESS, code, BatchHandleResultConstant.MATERIAL));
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
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_CHECKED, code, BatchHandleResultConstant.FACTORY));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                boolean result = materialRepository.delMaterial(materialEntity.getId());
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_FAIL, code, BatchHandleResultConstant.FACTORY));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_SUCCESS, code, BatchHandleResultConstant.FACTORY));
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
    public Response importSave(MaterialImportEntity entity) {
        Integer importType = entity.getImportType();
        MaterialEntity materialEntity = materialRepository.getByCode(entity.getCode());

        //覆盖:存在原数据且未审核则直接修改、不可追加新数据
        if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
            if(ObjectUtil.isNotNull(materialEntity)){
                if(CheckStatusType.CHECKED.equals(materialEntity.getBillState())){
                    return Response.fail(BasicDataResponseCode.MATERIAL_STATUS_SUCCESS, entity.getCode());
                }
                materialRepository.edit(entity);
            }else{
                return Response.fail(BasicDataResponseCode.MATERIAL_STATUS_FAIL, entity.getCode());
            }
        }

        //追加：存在原数据直接略过、不存在直接添加
        if (importType.equals(ImportTypeEnum.APPEND.getType())) {
            if(ObjectUtil.isNotNull(materialEntity)){
                return Response.fail(BasicDataResponseCode.MATERIAL_IS_EXISTED, entity.getCode());
            }
            materialRepository.add(entity);
        }
        return Response.OK_VOID;
    }

    @Override
    public List<MaterialOutInfo> materialQueryAll() {
        return materialConverter.entitiesToOutList(materialRepository.queryAll());
    }

    @Override
    public MaterialEntity detail(String materialCode) {
        return materialRepository.getByCode(materialCode);
    }

    @Override
    public List<MaterialOutInfo> queryAllByCode(String materialCode) {
        if(!StringUtils.isNullOrEmpty(materialCode)){
            return materialConverter.entitiesToOutList(materialRepository.queryAllByCode(materialCode));
        }

        return materialConverter.entitiesToOutList(materialRepository.queryAll());
    }

    @Override
    public List<MaterialOutInfo> listAvailable() {
        MaterialQueryEntity materialQueryEntity = new MaterialQueryEntity();
        materialQueryEntity.setBillState(OperationType.CHECK);
        return materialConverter.entitiesToOutList(materialRepository.list(materialQueryEntity));
    }
}
