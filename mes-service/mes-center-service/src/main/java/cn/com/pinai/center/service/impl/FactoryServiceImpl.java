package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.FactoryAddReq;
import cn.com.pinai.center.bean.api.req.FactoryHandleReq;
import cn.com.pinai.center.bean.api.req.FactoryQueryReq;
import cn.com.pinai.center.bean.api.req.FactoryUpdateReq;
import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.center.bean.entity.FactoryQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.OperationType;
import cn.com.pinai.center.converter.FactoryConverter;
import cn.com.pinai.center.repository.FactoryRepository;
import cn.com.pinai.center.repository.WorkshopRepository;
import cn.com.pinai.center.service.FactoryServicel;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.user.api.resp.FactoryOutInfo;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 工厂管理impl
 *
 * @author sw
 * @date 2021/12/24 9:36
 */
@Service
@Slf4j
public class FactoryServiceImpl implements FactoryServicel {

    @Resource
    private FactoryRepository factoryRepository;

    @Resource
    private WorkshopRepository workshopRepository;

    @Resource
    private FactoryConverter factoryConverter;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public PageResult<FactoryOutInfo> factoryQuery(FactoryQueryReq factoryQueryReq) {
        FactoryQueryEntity factoryQueryEntity = factoryConverter.reqToFactoryQueryEntity(factoryQueryReq);
        PageResult<FactoryEntity> pageResult = factoryRepository.factoryPageQuery(factoryQueryEntity);
        return factoryConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public List<FactoryOutInfo> factoryQueryAll() {
        return factoryConverter.entitiesToOutList(factoryRepository.factoryQueryAll());
    }

    @Override
    public FactoryOutInfo addFactory(FactoryAddReq factoryAddReq) {
        FactoryEntity factory = factoryRepository.getByName(factoryAddReq.getName());
        Assert.isNull(factory, BasicDataResponseCode.FACTORY_EXISTED);
        FactoryEntity factoryEntity = factoryConverter.factoryAddReqToEntity(factoryAddReq);
        String factoryCode = idGenerator.generateFactoryCode();
        factoryEntity.setCode(factoryCode);
        factoryEntity.setStatus(CheckStatusType.NO_CHECK);
        factoryRepository.insertFactory(factoryEntity);
        return factoryConverter.entityToOut(factoryEntity);
    }

    @Override
    public FactoryOutInfo updateFactory(FactoryUpdateReq factoryUpdateReq) {
        FactoryEntity factory = factoryRepository.getByName(factoryUpdateReq.getName());
        FactoryEntity factoryEntity = factoryConverter.factoryUpdateReqToEntity(factoryUpdateReq);
        //工厂名称重复
        if (factory != null) {
            if (!factoryUpdateReq.getId().equals(factory.getId())) {
                throw new BusinessException(BasicDataResponseCode.FACTORY_EXISTED);
            }
        }
        factoryRepository.updateFactory(factoryEntity);
        return factoryConverter.entityToOut(factoryEntity);
    }

    @Override
    public HandleResultOutInfo handleFactory(FactoryHandleReq factoryHandleReq) {
        HandleResultOutInfo handleResultOutInfo = new HandleResultOutInfo();
        int successTotal = 0;
        int failTotal = 0;
        Integer type = factoryHandleReq.getType();
        List<Long> ids = factoryHandleReq.getIds();
        List<HandleResultDto> handleResultDtos = new ArrayList<>();
        for (Long id : ids) {
            HandleResultDto handleResultDto = new HandleResultDto();
            FactoryEntity factoryEntity = factoryRepository.getById(id);
            String code = factoryEntity.getCode();
            Integer status = factoryEntity.getStatus();
            //审核
            if (OperationType.CHECK.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.CHECK_OPERATION, code));
                //已审核
                if (CheckStatusType.CHECKED.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_CHECK, code, BatchHandleResultConstant.FACTORY));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                factoryEntity.setStatus(OperationType.CHECK);
                factoryEntity.setCheckTime(new Date());
                factoryEntity.setCheckUser(TokenHelper.getUsername());
                boolean result = factoryRepository.updateFactory(factoryEntity);

                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_FAIL, code, BatchHandleResultConstant.FACTORY));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_SUCCESS, code, BatchHandleResultConstant.FACTORY));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

            Boolean resultByFactoryId = workshopRepository.getResultByFactoryId(code);

            //反审核
            if (OperationType.DE_APPROVAL.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.DE_APPROVAL_OPERATION, code));
                //未审核
                if (CheckStatusType.NO_CHECK.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_DE_APPROVAL, code, BatchHandleResultConstant.FACTORY));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                //有关联车间
                if (resultByFactoryId) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_ASSOCIATED, code, BatchHandleResultConstant.FACTORY, BatchHandleResultConstant.WORK_SHOP));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                factoryEntity.setStatus(OperationType.DE_APPROVAL);
                boolean result = factoryRepository.updateFactory(factoryEntity);
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_FAIL, code, BatchHandleResultConstant.FACTORY));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_SUCCESS, code, BatchHandleResultConstant.FACTORY));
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

                //有关联车间
                if (resultByFactoryId) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_ASSOCIATED, code, BatchHandleResultConstant.FACTORY, BatchHandleResultConstant.WORK_SHOP));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                boolean result = factoryRepository.delFactory(factoryEntity.getId());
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
}
