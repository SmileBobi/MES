package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 维修预警状态枚举
 *
 * @author junhe
 * @date 2024/03/12
 */
@Getter
@AllArgsConstructor
public enum MaintenanceWarningEnum {
    SUCCEED(1, "已完成"),
    FAIL(0, "预警中");

    private Integer status;

    private String desc;

    public static MaintenanceWarningEnum getEnumByStatus(Integer status) {
        for (MaintenanceWarningEnum reviewEnum : MaintenanceWarningEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        MaintenanceWarningEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
