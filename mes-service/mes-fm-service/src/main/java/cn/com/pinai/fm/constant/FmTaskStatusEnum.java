package cn.com.pinai.fm.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum FmTaskStatusEnum {

    /**
     * 初始化
     */
    INIT("00"),
    /**
     * 执行中
     */
    EXECUTING("10"),
    /**
     * 完成
     */
    COMPLETE("20"),
    /**
     * 取消
     */
    CANCELED("21"),
    /**
     * 异常
     */
    ERROR("30");

    private final String status;

}
