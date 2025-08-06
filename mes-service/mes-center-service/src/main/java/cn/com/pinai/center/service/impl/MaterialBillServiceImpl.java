package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.MaterialHandleReq;
import cn.com.pinai.center.bean.api.resp.MaterialBillOutput;
import cn.com.pinai.center.bean.api.resp.MaterialBillQueryOutput;
import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.OperationType;
import cn.com.pinai.center.converter.MaterialBillConverter;
import cn.com.pinai.center.repository.MaterialBillRepository;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.repository.TcoFeedingRepository;
import cn.com.pinai.center.service.MaterialBillService;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 物料清单表 服务实现类
* </p>
*
* @author pinai
* @since 2023-05-30 09:23:14
*/
@Service
public class MaterialBillServiceImpl implements MaterialBillService {

    @Resource
    private MaterialBillRepository materialBillRepository;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private MaterialBillConverter materialBillConverter;

    @Override
    public void add(MaterialBillEntity materialBillEntity) {
        String materialCode = materialBillEntity.getMaterialCode();
        MaterialEntity materialEntity = materialRepository.getByCode(materialCode);
        Assert.isFalse(ObjectUtil.isNull(materialEntity), BasicDataResponseCode.MATERIAL_STATUS_FAIL, materialCode);

        String tcoMaterialCode = materialBillEntity.getTcoMaterialCode();
        Assert.isFalse(materialCode.equals(tcoMaterialCode), BasicDataResponseCode.MATERIAL_IS_ERROR, materialCode,tcoMaterialCode);
        MaterialEntity tcoMaterialEntity = materialRepository.getByCode(tcoMaterialCode);
        Assert.isFalse(ObjectUtil.isNull(tcoMaterialEntity), BasicDataResponseCode.MATERIAL_STATUS_FAIL, tcoMaterialCode);


        MaterialBillEntity entity = materialBillRepository.getByEntity(materialBillEntity);
        Assert.isTrue(ObjectUtil.isNull(entity), BasicDataResponseCode.MATERIAL_IS_EXISTED, materialCode);




        Assert.isTrue(materialBillEntity.getDosage().compareTo(BigDecimal.ZERO) > 0, BasicDataResponseCode.DOSAGE_IS_ERROR);

        materialBillEntity.setMaterialName(materialEntity.getName());
        materialBillEntity.setTcoMaterialName(tcoMaterialEntity.getName());
        // TODO:校验重复、生成序列号
        materialBillRepository.add(materialBillEntity);
    }

    @Override
    public void edit(MaterialBillEntity materialBillEntity) {
        Assert.isTrue(materialBillEntity.getDosage().compareTo(BigDecimal.ZERO) > 0, BasicDataResponseCode.DOSAGE_IS_ERROR);
        materialBillRepository.edit(materialBillEntity);
    }

    @Override
    public PageResult<MaterialBillEntity> pageQuery(MaterialBillQueryEntity materialBillQueryEntity, PageQueryEntity
    pageQueryEntity) {
        PageResult<MaterialBillEntity> pageResult = materialBillRepository.pageQuery(materialBillQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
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
            MaterialBillEntity materialBillEntity = materialBillRepository.getById(id);
            String code = materialBillEntity.getMaterialCode();
            Integer status = materialBillEntity.getBillState();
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

                materialBillEntity.setBillState(OperationType.CHECK);
                boolean result = materialBillRepository.update(materialBillEntity);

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

                materialBillEntity.setBillState(OperationType.DE_APPROVAL);
                boolean result = materialBillRepository.update(materialBillEntity);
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

                boolean result = materialBillRepository.delById(materialBillEntity.getId());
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
    public List<MaterialBillQueryOutput> getByMaterialCode(String materialCode) {
        List<MaterialBillEntity> billEntities = materialBillRepository.getByMaterialCode(materialCode);
        Assert.isTrue(billEntities.size() > 0, BasicDataResponseCode.TCO_MATERIAL_IS_NULL);
        return materialBillConverter.entitiesToQueryOutList(billEntities);
    }

    @Override
    public MaterialBillEntity getByEntity(MaterialBillEntity materialBillEntity) {
        return  materialBillRepository.getByEntity(materialBillEntity);
    }
}