package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 开裂操作类型枚举
 */
@Getter
@AllArgsConstructor
public enum CrackOperationTypeEnum {
    PERSON_FIRST_JUDGMENT("1", "人工初判"),
    PERSON_REPEAT_JUDGMENT("2", "人工复判"),
    EQUIPMENT_FIRST_JUDGMENT("3", "设备初判"),
    EQUIPMENT_REPEAT_JUDGMENT("4", "设备复判");

    private String type;

    private String desc;

    public static CrackOperationTypeEnum getEnumByType(String type) {
        for (CrackOperationTypeEnum operationTypeEnum : CrackOperationTypeEnum.values()) {
            if (operationTypeEnum.getType().equals(type)) {
                return operationTypeEnum;
            }
        }
        return null;
    }

    public static CrackOperationTypeEnum getEnumByDesc(String desc) {
        for (CrackOperationTypeEnum operationTypeEnum : CrackOperationTypeEnum.values()) {
            if (operationTypeEnum.getDesc().equals(desc)) {
                return operationTypeEnum;
            }
        }
        return null;
    }
}
