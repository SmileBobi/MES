package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BackUpTaskEnum {

    BACK_UP_TASK_TRUE("true", "运行定时任务"),
    BACK_UP_TASK_FALSE("false", "不运行定时任务");

    private final String value;
    private final String desc;
}
