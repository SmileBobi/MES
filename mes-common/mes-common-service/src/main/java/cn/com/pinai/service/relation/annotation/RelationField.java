package cn.com.pinai.service.relation.annotation;

import java.lang.annotation.*;

/**
 * 关联属性
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RelationField {

    /**
     * 关联处理器标识
     */
    String relationFor();

    /**
     * 关联对象属性
     */
    String field();

    /**
     * 关联条件
     */
    RelationCondition relationCondition();

    /**
     * 特殊条件
     */
    SpecificCondition[] specificConditions() default {};

    /**
     * 是否使用缓存
     */
    boolean useCache() default true;

    /**
     * 缓存失效时间，单位：s
     */
    int cacheTimeout() default 60;

}
