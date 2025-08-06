package cn.com.pinai.sequence.core;

import cn.com.pinai.sequence.config.CacheProperties;
import cn.com.pinai.sequence.config.SequenceProperties;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class SequenceConfigLoader {

    private static final int DEFAULT_STEP = 1000;
    private static final int DEFAULT_RETRY_TIMES = 100;

    @Autowired
    private SequenceProperties sequenceProperties;

    private int defaultStep;
    private int defaultRetryTimes;

    private Map<String, CacheProperties> propertiesMap;

    @PostConstruct
    public void onload() {
        // 加载默认step
        if (sequenceProperties.getStep() != null) {
            defaultStep = sequenceProperties.getStep();
        } else {
            defaultStep = DEFAULT_STEP;
        }
        // 加载默认retryTimes
        if (sequenceProperties.getRetryTimes() != null) {
            defaultRetryTimes = sequenceProperties.getRetryTimes();
        } else {
            defaultRetryTimes = DEFAULT_RETRY_TIMES;
        }

        List<CacheProperties> rows = sequenceProperties.getRows();
        if (CollectionUtil.isNotEmpty(rows)) {
            Map<String, CacheProperties> map = new ConcurrentHashMap<>();
            for (CacheProperties cacheProperties : rows) {
                if (map.containsKey(cacheProperties.getName())) {
                    log.error("Sequence config duplicated name : {} , ignored", cacheProperties.getName());
                } else {
                    if (cacheProperties.getStep() == null) {
                        cacheProperties.setStep(DEFAULT_STEP);
                    }
                    if (cacheProperties.getRetryTimes() == null) {
                        cacheProperties.setRetryTimes(DEFAULT_RETRY_TIMES);
                    }
                    map.put(cacheProperties.getName(), cacheProperties);
                }
            }
            propertiesMap = map;
        }
    }

    public Integer loadStep(String name) {
        return MapUtil.isNotEmpty(propertiesMap) && propertiesMap.containsKey(name) ?
                propertiesMap.get(name).getStep() :
                defaultStep;
    }

    public Integer loadRetryTimes(String name) {
        return MapUtil.isNotEmpty(propertiesMap) && propertiesMap.containsKey(name) ?
                propertiesMap.get(name).getRetryTimes() : defaultRetryTimes;
    }

}
