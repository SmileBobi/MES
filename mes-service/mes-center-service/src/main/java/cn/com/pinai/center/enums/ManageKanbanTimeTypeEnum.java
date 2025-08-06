package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 管理层看板时间类型枚举
 *
 * @author pinai
 * @date 2022/1/17
 */
@Getter
@AllArgsConstructor
public enum ManageKanbanTimeTypeEnum {
    YESTERDAY("yesterday", "昨日"),
    WEEK("week", "本周"),
    MONTH("month", "本月"),
    YEAR("year", "本年"),
    CALENDAR("calendar", "日历时间"),
    ;

    private String type;

    private String desc;

    public static ManageKanbanTimeTypeEnum getEnumByType(String type) {
        for (ManageKanbanTimeTypeEnum checkTypeEnum : ManageKanbanTimeTypeEnum.values()) {
            if (checkTypeEnum.getType().equals(type)) {
                return checkTypeEnum;
            }
        }
        return null;
    }
}
