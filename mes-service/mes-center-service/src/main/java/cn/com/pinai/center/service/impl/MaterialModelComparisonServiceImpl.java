package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.MaterialModelComparisonHandleReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonQueryReq;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonEntity;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonQueryEntity;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.OperationType;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.converter.MaterialModelComparisonConverter;
import cn.com.pinai.center.repository.MaterialModelComparisonRepository;
import cn.com.pinai.center.service.MaterialModelComparisonService;
import cn.com.pinai.center.service.MaterialServicel;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.center.bean.api.resp.MaterialModelComparisonOutInfo;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 物料管理impl
 *
 * @author sw
 * @date 2021/12/24 9:34
 */
@Service
@Slf4j
public class MaterialModelComparisonServiceImpl implements MaterialModelComparisonService {
    @Resource
    private MaterialModelComparisonRepository materialRepository;
    @Resource
    private MaterialModelComparisonConverter materialModelComparisonConverter;
    @Resource
    private MaterialServicel materialService;

    @Override
    public Boolean add(MaterialModelComparisonEntity entity) {
        // 判重
        MaterialModelComparisonEntity oldEntity = materialRepository.getByCode(entity.getCode());
        Assert.isFalse(ObjectUtil.isNotEmpty(oldEntity), TcoFeedingRelationResponseCode.MATERIAL_MODEL_EXIST);
        // 根据物料编码查询物料信息
        MaterialEntity materialEntity = materialService.detail(entity.getCode());
        entity.setName(materialEntity.getName());
        entity.setBillState(CheckStatusType.NO_CHECK);
        return materialRepository.add(entity);
    }


    @Override
    public Boolean edit(MaterialModelComparisonEntity entity) {
        return materialRepository.edit(entity);
    }

    @Override
    public PageResult<MaterialModelComparisonOutInfo> materialModelComparisonQuery(MaterialModelComparisonQueryReq materialQueryReq) {
        MaterialModelComparisonQueryEntity materialQueryEntity = materialModelComparisonConverter.queryToEntity(materialQueryReq);
        PageResult<MaterialModelComparisonEntity> pageResult = materialRepository.materialModelComparisonQuery(materialQueryEntity);
        InjectRelation.inject(pageResult);
        return materialModelComparisonConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public Boolean delete(String code) {
        return materialRepository.delete(code);
    }

    @Override
    public HandleResultOutInfo handleMaterial(MaterialModelComparisonHandleReq materialHandleReq) {
        HandleResultOutInfo handleResultOutInfo = new HandleResultOutInfo();
        int successTotal = 0;
        int failTotal = 0;
        Integer type = materialHandleReq.getType();
        List<Long> ids = materialHandleReq.getIds();
        List<HandleResultDto> handleResultDtos = new ArrayList<>();
        for (Long id : ids) {
            HandleResultDto handleResultDto = new HandleResultDto();
            MaterialModelComparisonEntity materialEntity = materialRepository.getById(id);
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
    public List<MaterialModelComparisonOutInfo> MaterialModelComparisonQueryAll() {
        return materialModelComparisonConverter.entitiesToOutList(materialRepository.queryAll());
    }

    @Override
    public MaterialModelComparisonEntity detail(String materialCode) {
        return materialRepository.getByCode(materialCode);
    }

    @Override
    public MaterialModelComparisonEntity getOne(String model, String code) {
        return materialRepository.getOne(model, code);
    }
}
