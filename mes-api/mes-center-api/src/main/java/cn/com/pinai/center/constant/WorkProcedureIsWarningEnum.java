package cn.com.pinai.center.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 工序是否预警
 *
 * @author pinai
 * @date 2022/2/24
 */
@Getter
@AllArgsConstructor
public enum WorkProcedureIsWarningEnum {
    OK(1, "是"),
    NO(2, "否");

    private Integer type;

    private String desc;

    public static WorkProcedureIsWarningEnum getEnumByType(Integer type) {
        for (WorkProcedureIsWarningEnum operationTypeEnum : WorkProcedureIsWarningEnum.values()) {
            if (operationTypeEnum.getType().equals(type)) {
                return operationTypeEnum;
            }
        }
        return null;
    }

    public static WorkProcedureIsWarningEnum getEnumByDesc(String desc) {
        for (WorkProcedureIsWarningEnum operationTypeEnum : WorkProcedureIsWarningEnum.values()) {
            if (operationTypeEnum.getDesc().equals(desc)) {
                return operationTypeEnum;
            }
        }
        return null;
    }
}
