package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 是否生效枚举
 */
@Getter
@AllArgsConstructor
public enum IsEffectiveStatusEnum {
    INEFFECTIVE(0, "未生效"),
    EFFECTIVE(1, "已生效");

    private Integer status;

    private String desc;

    public static IsEffectiveStatusEnum getEnumByType(Integer status) {
        for (IsEffectiveStatusEnum reviewEnum : IsEffectiveStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }
}
