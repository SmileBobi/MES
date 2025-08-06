package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ScheduledTaskEnum {

    SCHEDULED_TASK_TRUE("true", "运行定时任务"),
    SCHEDULED_TASK_FALSE("false", "不运行定时任务");

    private final String value;
    private final String desc;
}
