package cn.com.pinai.core.annotation;

import cn.com.pinai.core.enums.QueryType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author linpl
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Query {

    /**
     * 数据库字段名，默认为空，则使用当前属性字段，驼峰转下划线
     */
    String field() default "";

    QueryType queryType() default QueryType.EQ;

}
