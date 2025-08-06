package cn.com.pinai.center.handler;

import cn.com.pinai.center.bean.entity.UacLogEntity;
import cn.com.pinai.center.repository.UacLogRepository;
import cn.com.pinai.core.bean.OperationLog;
import cn.com.pinai.core.constant.IdentifierConstant;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.service.event.EventConsume;
import cn.com.pinai.service.event.EventHandler;
import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@Slf4j
@EventConsume(identifier = IdentifierConstant.RECORD_LOG)
public class RecordLogHandler implements EventHandler<OperationLog> {

    @Resource
    private UacLogRepository uacLogRepository;

    @Override
    public boolean process(OperationLog operationLog) {
        UacLogEntity uacLogEntity = new UacLogEntity();
        uacLogEntity.setId(UuidHelper.getSimpleUuid());
        uacLogEntity.setLogType(operationLog.getLogType());
        uacLogEntity.setLogName(operationLog.getLogName());
        uacLogEntity.setIp(operationLog.getIp());
        uacLogEntity.setRequestData(JSONUtil.toJsonStr(operationLog.getRequestData()));
        uacLogEntity.setRequestUrl(operationLog.getRequestUrl());
        uacLogEntity.setResult(operationLog.getResult().ordinal());
        uacLogEntity.setResponseData(JSONUtil.toJsonStr(operationLog.getResponseData()));
        uacLogEntity.setErrorMessage(ExceptionUtil.getMessage(operationLog.getThrowable()));
        uacLogEntity.setErrorStack(operationLog.getThrowable() != null ?
                ExceptionUtil.stacktraceToString(operationLog.getThrowable()) : StrUtil.EMPTY);
        uacLogEntity.setClassName(operationLog.getClassName());
        uacLogEntity.setMethodName(operationLog.getMethodName());
        uacLogEntity.setStartTime(operationLog.getStartTime());
        uacLogEntity.setEndTime(operationLog.getEndTime());
        uacLogEntity.setCostMillis(operationLog.getCostMillis());
        if (operationLog.getUserSessionEntity() != null) {
            uacLogEntity.setUserId(operationLog.getUserSessionEntity().getUserId());
            uacLogEntity.setUsername(operationLog.getUserSessionEntity().getUsername());
        }
        uacLogRepository.add(uacLogEntity);
       // uacLogEntity.setId(null);
       // uacLogRepository.dataBaseSave(uacLogEntity);
        return true;
    }
}
