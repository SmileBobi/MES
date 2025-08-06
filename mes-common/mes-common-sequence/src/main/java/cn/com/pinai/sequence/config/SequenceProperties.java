package cn.com.pinai.sequence.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties("sequence.cache")
public class SequenceProperties {

    private Integer step;
    private Integer retryTimes;
    private List<CacheProperties> rows;

    public SequenceProperties() {
    }

}
