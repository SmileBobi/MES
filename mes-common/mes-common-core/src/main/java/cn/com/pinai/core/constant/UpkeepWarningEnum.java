package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 保养预警状态枚举
 *
 * @author junhe
 * @date 2024/03/12
 */
@Getter
@AllArgsConstructor
public enum UpkeepWarningEnum {
    SUCCEED(1, "已保养"),
    FAIL(0, "预警中");

    private Integer status;

    private String desc;

    public static UpkeepWarningEnum getEnumByStatus(Integer status) {
        for (UpkeepWarningEnum reviewEnum : UpkeepWarningEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        UpkeepWarningEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
