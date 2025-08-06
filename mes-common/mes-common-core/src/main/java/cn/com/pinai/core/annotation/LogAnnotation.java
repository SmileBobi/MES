package cn.com.pinai.core.annotation;

import cn.com.pinai.core.enums.LogType;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogAnnotation {

    LogType logType() default LogType.OPERATION;

    boolean saveRequest() default true;

    boolean saveResponse() default true;

}
