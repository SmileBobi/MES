package cn.com.pinai.core.bean.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author sw
 * @date 2022/3/23 14:49
 */
@Data
public class BaseTimeIntervalEntity {

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
