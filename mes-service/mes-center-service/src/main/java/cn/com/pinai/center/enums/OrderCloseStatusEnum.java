package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 产品订单关闭枚举
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum OrderCloseStatusEnum {
    MANUAL(1, "手动结案"),
    AUTOMATIC(2, "自动结案"),
    NO(3, "未结案");

    private Integer status;

    private String desc;

    public static OrderCloseStatusEnum getEnumByType(String type) {
        for (OrderCloseStatusEnum reviewEnum : OrderCloseStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }
}
