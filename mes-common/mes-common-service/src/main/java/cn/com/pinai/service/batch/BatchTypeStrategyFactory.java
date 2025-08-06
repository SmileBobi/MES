package cn.com.pinai.service.batch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BatchTypeStrategyFactory {

    private static final Map<BatchTypeEnum, BatchHandler> cache = new ConcurrentHashMap<>();

    @Autowired
    public BatchTypeStrategyFactory(List<BatchHandler> deviceTaskStrategyList) {
        for (BatchHandler deviceTaskStrategy : deviceTaskStrategyList) {
            BatchTypeAnnotation annotation = deviceTaskStrategy.getClass().getAnnotation(BatchTypeAnnotation.class);
            if (annotation != null) {
                cache.put(annotation.value(), deviceTaskStrategy);
            }
        }
    }

    public static BatchHandler getStrategy(String type) {
        BatchTypeEnum deviceTypeEnum = BatchTypeEnum.getEnumByType(type);
        return cache.get(deviceTypeEnum);
    }

}
