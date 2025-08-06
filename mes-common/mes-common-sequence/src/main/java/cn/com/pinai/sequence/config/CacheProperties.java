package cn.com.pinai.sequence.config;

import lombok.Data;

@Data
public class CacheProperties {

    private String name;
    private Integer step;
    private Integer retryTimes;

}
