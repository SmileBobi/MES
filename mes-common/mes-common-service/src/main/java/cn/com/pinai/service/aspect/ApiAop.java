package cn.com.pinai.service.aspect;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.OperationLog;
import cn.com.pinai.core.bean.req.Request;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.IdentifierConstant;
import cn.com.pinai.core.constant.ResultType;
import cn.com.pinai.core.enums.LogType;
import cn.com.pinai.core.exception.BaseException;
import cn.com.pinai.core.exception.ExceptionConverter;
import cn.com.pinai.core.exception.NotLoginException;
import cn.com.pinai.core.helper.RequestUtil;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.constant.NoLoggedCode;
import cn.com.pinai.service.event.EventProducer;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;

@Aspect
@Slf4j
@Component
@Order(1)
public class ApiAop {

    @Autowired
    private EventProducer eventProducer;

    @Pointcut("execution(* cn.com.pinai.*.controller..*.*(..))")
    public void pointcut() {
    }

    @Around("pointcut()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Date startTime = new Date();
        try {
            // 校验入参
            Object[] args = joinPoint.getArgs();

            checkParam(args);

            Object result = joinPoint.proceed();

            successLog(startTime, joinPoint, result);

            return result;
        } catch (Throwable throwable) {
            if (!(throwable instanceof BaseException)) {
                log.error("系统异常", throwable);
            }
            BaseException exception = ExceptionConverter.transException(throwable);
            Response<Object> response = Response.fail(exception.getErrorCode(), exception.getErrorMessage());
            failLog(startTime, joinPoint, response, throwable);
            return response;
        }
    }

    private void failLog(Date startTime, JoinPoint joinPoint, Response response, Throwable throwable) {
        try {
            log(startTime, joinPoint, response, throwable);
        } catch (Exception e) {
            log.error("记录失败日志异常", e);
        }
    }

    private void successLog(Date startTime, JoinPoint joinPoint, Object result) {
        try {
            log(startTime, joinPoint, result, null);
        } catch (Exception e) {
            log.error("记录成功日志异常", e);
        }
    }

    private void log(Date startTime, JoinPoint joinPoint, Object result, Throwable throwable) throws Exception {
        if (throwable instanceof NotLoginException) {
            return;
        }
        Class<?> targetCls = joinPoint.getTarget().getClass();
        MethodSignature ms = (MethodSignature) joinPoint.getSignature();
        Method targetMethod = targetCls.getDeclaredMethod(ms.getName(), ms.getParameterTypes());
        LogAnnotation logAnnotation = targetMethod.getAnnotation(LogAnnotation.class);
        if (logAnnotation == null && throwable == null) {
            return;
        }
        // 指定失败信息不会被记录
        if (throwable != null && Arrays.stream(NoLoggedCode.messages).anyMatch(item -> item.equals(throwable.getMessage()))) {
            return;
        }

        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = null;
        if (requestAttributes != null) {
            request = requestAttributes.getRequest();
        }
        if (request == null) {
            return;
        }

        String requestURI = request.getRequestURI();
        boolean saveRequest = logAnnotation == null || logAnnotation.saveRequest();
        boolean saveResponse = logAnnotation == null || logAnnotation.saveRequest();
        LogType logType = logAnnotation == null ? LogType.EXCEPTION : logAnnotation.logType();

        Date endTime = new Date();
        OperationLog operationLog = OperationLog.builder()
                .startTime(startTime)
                .endTime(endTime)
                .className(targetCls.getName())
                .methodName(ms.getName())
                .ip(RequestUtil.getRemoteAddr(request))
                .requestUrl(requestURI)
                .requestData(saveRequest ? Arrays.asList(joinPoint.getArgs()) : null)
                .responseData(saveResponse ? result : null)
                .result(throwable == null ? ResultType.SUCCESS : ResultType.FAIL)
                .throwable(throwable instanceof BaseException ? null : throwable)
                .costMillis(DateUtil.betweenMs(startTime, endTime))
                .userSessionEntity(TokenHelper.getUserInfo())
                .logType(logType.getType())
                .logName(logType.getName())
                .build();

        log.info(JSONUtil.toJsonStr(operationLog));

        eventProducer.post(IdentifierConstant.RECORD_LOG, operationLog);
    }

    private void checkParam(Object[] args) {
        for (Object arg : args) {
            if (arg == null) {
                continue;
            }
            if (arg instanceof Request) {
                ((Request) arg).checkInput();
            } else if (Collection.class.isAssignableFrom(arg.getClass())) {
                Collection collection = (Collection) arg;
                checkParam(collection.toArray());
            }
        }
    }

}
