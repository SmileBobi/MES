package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * CCD操作类型枚举
 *
 * @author pinai
 * @date 2022/2/24
 */
@Getter
@AllArgsConstructor
public enum CCDOperationTypeEnum {
    FIRST_JUDGMENT("1", "初判"),
    REPEAT_JUDGMENT("2", "复判");

    private String type;

    private String desc;

    public static CCDOperationTypeEnum getEnumByType(String type) {
        for (CCDOperationTypeEnum operationTypeEnum : CCDOperationTypeEnum.values()) {
            if (operationTypeEnum.getType().equals(type)) {
                return operationTypeEnum;
            }
        }
        return null;
    }

    public static CCDOperationTypeEnum getEnumByDesc(String desc) {
        for (CCDOperationTypeEnum operationTypeEnum : CCDOperationTypeEnum.values()) {
            if (operationTypeEnum.getDesc().equals(desc)) {
                return operationTypeEnum;
            }
        }
        return null;
    }
}
