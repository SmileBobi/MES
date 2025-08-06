package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 订单类别枚举
 * 确认
 *
 * @author ljzhong
 */
@Getter
@AllArgsConstructor
public enum OrderTypeEnum {
    NPI("1", "NPI"),
    量产("2", "量产");

    private String status;

    private String desc;

    public static OrderTypeEnum getEnumByType(String status) {
        for (OrderTypeEnum reviewEnum : OrderTypeEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static OrderTypeEnum getEnumByDesc(String desc) {
        for (OrderTypeEnum reviewEnum : OrderTypeEnum.values()) {
            if (reviewEnum.getDesc().equals(desc)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByType(String status) {
        OrderTypeEnum statusEnum = getEnumByType(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
