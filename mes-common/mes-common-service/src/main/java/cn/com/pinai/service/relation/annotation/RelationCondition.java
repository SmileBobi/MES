package cn.com.pinai.service.relation.annotation;

import java.lang.annotation.*;

@Inherited
@Documented
@Target({ElementType.LOCAL_VARIABLE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RelationCondition {

    String selfField();

    String batchRelationField() default "";

    String resultRelationField() default "";

}
