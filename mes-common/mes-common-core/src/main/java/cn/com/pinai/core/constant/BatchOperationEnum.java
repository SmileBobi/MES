package cn.com.pinai.core.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 批处理操作枚举
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum BatchOperationEnum {
    REVIEW("10", "审核"),
    AGAINST_REVIEW("20", "反审核"),
    DELETE("30", "删除"),
    ENABLE("40", "启用"),
    DISABLE("50", "禁用"),
    RESET_PASSWORD("60", "重置密码"),
    ORDER_CLOSE("70", "订单手动结案"),
    START_MAINTAINANCE("80", "开始保养"),
    END_MAINTAINANCE("90", "结束保养"),
    ;

    private String type;

    private String desc;

    public static BatchOperationEnum getEnumByStatus(String type) {
        for (BatchOperationEnum reviewEnum : BatchOperationEnum.values()) {
            if (reviewEnum.getType().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }
}
