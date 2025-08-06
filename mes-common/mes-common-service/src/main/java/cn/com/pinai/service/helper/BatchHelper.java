package cn.com.pinai.service.helper;

import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.BatchHandleInfoEntity;
import cn.com.pinai.core.bean.entity.HandleEntity;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.BatchOperationEnum;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeStrategyFactory;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Function;

/**
 * 批助手
 *
 * @author pinai
 * @date 2022/01/04
 */
@Slf4j
@Component
public class BatchHelper {


    public BatchHandleEntity handler(String type, BatchEntity batchEntity) {
        BatchHandler batchHandler = BatchTypeStrategyFactory.getStrategy(type);
        Assert.notNull(batchHandler, BatchHandleResponseCode.GET_SERVICE_IMPL_IS_NULL, type);
        String operationType = batchEntity.getOperationType();
        List<String> identifyingList = batchEntity.getIdentifyingList();
        BatchHandleEntity batchHandleEntity = new BatchHandleEntity(operationType, identifyingList.size());
        if (BatchOperationEnum.DELETE.getType().equals(operationType)) {
            deleteHandle(batchHandler, identifyingList, batchHandleEntity);
        } else if (BatchOperationEnum.AGAINST_REVIEW.getType().equals(operationType)) {
            againstReviewHandle(batchHandler, identifyingList, batchHandleEntity);
        } else if (BatchOperationEnum.REVIEW.getType().equals(operationType)) {
            reviewHandle(batchHandler, identifyingList, batchHandleEntity);
        } else if (BatchOperationEnum.RESET_PASSWORD.getType().equals(operationType)) {
            resetPasswordHandle(batchHandler, identifyingList, batchHandleEntity);
        } else if (BatchOperationEnum.ORDER_CLOSE.getType().equals(operationType)) {
            orderCloseHandle(batchHandler, identifyingList, batchHandleEntity);
        }
        return batchHandleEntity;
    }

    private void orderCloseHandle(BatchHandler batchHandler, List<String> identifyingList, BatchHandleEntity batchHandleEntity) {
        for (String identifying : identifyingList) {
            HandleEntity entity = new HandleEntity(identifying);
            try {
                batchHandler.batchOrderCloseHandler(batchHandler.checkEntityExist(identifying), identifying);
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.ORDER_CLOSE_SUCCESS.getMessage(), identifying));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
    }

    private void deleteHandle(BatchHandler batchHandler, List<String> identifyingList, BatchHandleEntity batchHandleEntity) {
        for (String identifying : identifyingList) {
            HandleEntity entity = new HandleEntity(identifying);
            try {
                batchHandler.batchDeleteHandler(batchHandler.checkEntityExist(identifying), identifying);
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.DELETE_SUCCESS.getMessage(), identifying));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(HandleResultType.FAIL);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
    }

    private void reviewHandle(BatchHandler batchHandler, List<String> identifyingList, BatchHandleEntity batchHandleEntity) {
        for (String identifying : identifyingList) {
            HandleEntity entity = new HandleEntity(identifying);
            try {

                batchHandler.batchReviewHandler(batchHandler.checkEntityExist(identifying), identifying);
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.REVIEW_SUCCESS.getMessage(), identifying));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(HandleResultType.FAIL);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
    }

    private void againstReviewHandle(BatchHandler batchHandler, List<String> identifyingList, BatchHandleEntity batchHandleEntity) {
        for (String identifying : identifyingList) {
            HandleEntity entity = new HandleEntity(identifying);
            try {
                batchHandler.batchAgainstReviewHandler(batchHandler.checkEntityExist(identifying), identifying);
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.AGAINST_REVIEW_SUCCESS.getMessage(), identifying));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(HandleResultType.FAIL);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
    }

    private void resetPasswordHandle(BatchHandler batchHandler, List<String> identifyingList, BatchHandleEntity batchHandleEntity) {
        for (String identifying : identifyingList) {
            HandleEntity entity = new HandleEntity(identifying);
            try {
                batchHandler.batchResetPasswordHandler(batchHandler.checkEntityExist(identifying), identifying);
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.RESET_PASSWORD_SUCCESS.getMessage(), identifying));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(HandleResultType.FAIL);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
    }

    public static BatchHandleEntity commonHelper(BatchEntity batchEntity, Function<BatchHandleInfoEntity, String> check, Function<String, Boolean> operate) {
        BatchHandleEntity batchHandleEntity = new BatchHandleEntity(batchEntity.getOperationType(), batchEntity.getIdentifyingList().size());
        List<String> identifyingList = batchEntity.getIdentifyingList();
        for (String id : identifyingList) {
            BatchHandleInfoEntity infoEntity = new BatchHandleInfoEntity(id, batchHandleEntity.getOperationType());
            HandleEntity entity = new HandleEntity(id);
            String checkResult = check.apply(infoEntity);
            if (StrUtil.isNotBlank(checkResult)) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(checkResult);
            } else {
                Boolean saveResult = operate.apply(id);
                if (saveResult) {
                    Integer successCount = batchHandleEntity.getSuccessCount();
                    batchHandleEntity.setSuccessCount(++successCount);
                    entity.setResult(HandleResultType.SUCCESS);
                    entity.setMessage(operateSuccess(infoEntity));
                } else {
                    Integer failCount = batchHandleEntity.getFailCount();
                    batchHandleEntity.setFailCount(++failCount);
                    entity.setMessage(operateFail(infoEntity));
                }
            }
            batchHandleEntity.getResultInfo().add(entity);
        }
        return batchHandleEntity;
    }

    private static String operateSuccess(BatchHandleInfoEntity entity) {
        String operationType = entity.getOperationType();
        String identifyingId = entity.getIdentifyingId();
        if (BatchOperationEnum.DELETE.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.DELETE_SUCCESS.getMessage(), identifyingId);
        } else if (BatchOperationEnum.AGAINST_REVIEW.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.AGAINST_REVIEW_SUCCESS.getMessage(), identifyingId);
        } else if (BatchOperationEnum.REVIEW.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.REVIEW_SUCCESS.getMessage(), identifyingId);
        } else if (BatchOperationEnum.RESET_PASSWORD.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.RESET_PASSWORD_SUCCESS.getMessage(), identifyingId);
        }
        return StrUtil.EMPTY;
    }

    private static String operateFail(BatchHandleInfoEntity entity) {
        String operationType = entity.getOperationType();
        String identifyingId = entity.getIdentifyingId();
        if (BatchOperationEnum.DELETE.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.DELETE_ERROR.getMessage(), identifyingId);
        } else if (BatchOperationEnum.AGAINST_REVIEW.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.AGAINST_REVIEW_ERROR.getMessage(), identifyingId);
        } else if (BatchOperationEnum.REVIEW.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.REVIEW_ERROR.getMessage(), identifyingId);
        } else if (BatchOperationEnum.RESET_PASSWORD.getType().equals(operationType)) {
            return formatMessage(BatchHandleResponseCode.REVIEW_ERROR.getMessage(), identifyingId);
        }
        return StrUtil.EMPTY;
    }

    private static String formatMessage(String prefix, Object... args) {
        return String.format(prefix, args);
    }
}
