package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 校验类型枚举
 *
 * @author pinai
 * @date 2022/1/17
 */
@Getter
@AllArgsConstructor
public enum CheckTypeEnum {
    CHECK_EQUIPMENT("1001", "设备校验");

    private String type;

    private String desc;

    public static CheckTypeEnum getEnumByType(String type) {
        for (CheckTypeEnum checkTypeEnum : CheckTypeEnum.values()) {
            if (checkTypeEnum.getType().equals(type)) {
                return checkTypeEnum;
            }
        }
        return null;
    }
}
