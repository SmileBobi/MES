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
public enum WorkProcedureIsRepeatTypeEnum {
    OK(1, "是"),
    NO(2, "否");

    private Integer type;

    private String desc;

    public static WorkProcedureIsRepeatTypeEnum getEnumByType(Integer type) {
        for (WorkProcedureIsRepeatTypeEnum operationTypeEnum : WorkProcedureIsRepeatTypeEnum.values()) {
            if (operationTypeEnum.getType().equals(type)) {
                return operationTypeEnum;
            }
        }
        return null;
    }

    public static WorkProcedureIsRepeatTypeEnum getEnumByDesc(String desc) {
        for (WorkProcedureIsRepeatTypeEnum operationTypeEnum : WorkProcedureIsRepeatTypeEnum.values()) {
            if (operationTypeEnum.getDesc().equals(desc)) {
                return operationTypeEnum;
            }
        }
        return null;
    }
}
