package cn.com.pinai.service.batch;


import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface BatchTypeAnnotation {

    BatchTypeEnum value();

}
