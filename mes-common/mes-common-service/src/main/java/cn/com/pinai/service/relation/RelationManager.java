package cn.com.pinai.service.relation;

import cn.com.pinai.service.relation.annotation.RelationHandler;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ReflectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class RelationManager {

    private static Map<String, RelationDescription> RELATION_MAP;

    @Autowired
    private ApplicationContext applicationContext;

    @PostConstruct
    public void startup() {
        Map<String, RelationService> beansOfType = applicationContext.getBeansOfType(RelationService.class);
        if (beansOfType.isEmpty()) {
            return;
        }
        Map<String, RelationDescription> map = new HashMap<>();
        for (RelationService relationDataService : beansOfType.values()) {
            Method[] methods = ReflectUtil.getPublicMethods(relationDataService.getClass());
            for (Method method : methods) {
                RelationHandler relationHandler = method.getAnnotation(RelationHandler.class);
                if (relationHandler == null) {
                    continue;
                }
                RelationDescription relationDescription = new RelationDescription();
                relationDescription.setParameterClass(method.getParameterTypes()[0]);
                relationDescription.setFunction(o -> {
                    try {
                        return (List<?>) method.invoke(relationDataService, o);
                    } catch (Exception e) {
                        log.error("执行数据关联方法异常", e);
                        return null;
                    }
                });
                map.put(relationHandler.value(), relationDescription);
            }
        }
        RELATION_MAP = MapUtil.unmodifiable(map);
    }

    public static RelationDescription getRelationDescription(String relationFor) {
        return RELATION_MAP.get(relationFor);
    }

}
