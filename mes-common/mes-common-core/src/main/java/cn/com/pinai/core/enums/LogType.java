package cn.com.pinai.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LogType {

    OPERATION("10", "操作日志"),
    AUTH("20", "认证日志"),
    EXCEPTION("30", "异常");

    private String type;
    private String name;

}
