package cn.com.pinai.core.aspect;

import cn.com.pinai.core.annotation.LogExecTime;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
@Order(1)
public class LogExecTimeAop {

    @Pointcut("@annotation(cn.com.pinai.core.annotation.LogExecTime)")
    public void pointcut(){}

    @SneakyThrows
    @Around(value = "pointcut()")
    public Object around(ProceedingJoinPoint joinPoint) {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            long spendTime = endTime - startTime;
            MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
            String methodName = methodSignature.toString();
            log.debug("method[ {} ]执行耗时[ {} ]", methodName, spendTime);
            try {
                LogExecTime logExecTime = joinPoint.getTarget().getClass()
                        .getDeclaredMethod(methodSignature.getName(), methodSignature.getParameterTypes())
                        .getAnnotation(LogExecTime.class);
                int slowTime = logExecTime.slowTime();
                if (spendTime > slowTime) {
                    log.warn("慢方法[ {} ]，耗时[ {} ]", methodName, spendTime);
                }
            } catch (Exception e) {
            }
        }
    }

}
