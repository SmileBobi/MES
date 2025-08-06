package cn.com.pinai.core.extension;

import cn.com.pinai.core.extension.dto.BizScenario;
import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 * @author linpl
 */
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@Component
public @interface Extension {

    /**
     * 身份识别标识
     */
    String[] bizId() default BizScenario.DEFAULT_BIZ_ID;

}
