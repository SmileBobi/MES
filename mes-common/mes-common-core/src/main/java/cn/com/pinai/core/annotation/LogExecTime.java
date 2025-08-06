package cn.com.pinai.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author linpl
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogExecTime {

    /**
     * 执行慢时间，默认 200 毫秒，当执行超过当前时间时，记录日志
     */
    int slowTime() default 200;

}
