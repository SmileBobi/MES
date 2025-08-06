package cn.com.pinai.core.extension.register;

import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.extension.ExtensionPointI;
import cn.com.pinai.core.extension.dto.BizScenario;
import cn.com.pinai.core.extension.dto.ExtensionCoordinate;
import cn.com.pinai.core.extension.repository.ExtensionRepository;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Map;

@Component
public class ExtensionRegister {

    @Autowired
    private ExtensionRepository extensionRepository;

    @Autowired
    private ApplicationContext applicationContext;

    @PostConstruct
    public void init() {
        Map<String, Object> extensionBeans = applicationContext.getBeansWithAnnotation(Extension.class);
        extensionBeans.values().forEach(extension -> this.doRegistration((ExtensionPointI) extension));
    }

    public void doRegistration(ExtensionPointI extensionPoint) {
        Class<?> extensionClz = extensionPoint.getClass();
        if (AopUtils.isAopProxy(extensionPoint)) {
            extensionClz = ClassUtils.getUserClass(extensionPoint);
        }
        Extension extensionAnn = AnnotationUtils.findAnnotation(extensionClz, Extension.class);
        String[] bizScenarios = extensionAnn.bizId();
        for (String bizId : bizScenarios) {
            BizScenario bizScenario = BizScenario.valueOf(bizId);
            List<Class<?>> interfaces = org.apache.commons.lang3.ClassUtils.getAllInterfaces(extensionClz);
            for (Class<?> anInterface : interfaces) {
                if (!ExtensionPointI.class.isAssignableFrom(anInterface)) {
                    continue;
                }
                if (anInterface == ExtensionPointI.class) {
                    continue;
                }
                ExtensionCoordinate extensionCoordinate = ExtensionCoordinate.valueOf(anInterface, bizScenario);
                ExtensionPointI preVal = extensionRepository.put(extensionCoordinate, extensionPoint);
                if (preVal != null) {
                    throw new RuntimeException("不允许重复注册拓展点 : " + extensionCoordinate);
                }
            }
        }
    }

}
