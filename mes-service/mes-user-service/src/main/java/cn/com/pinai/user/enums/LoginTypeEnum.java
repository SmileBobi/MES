package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum LoginTypeEnum {

    COMMON("10", "正常用户"),
    PRODUCT_LINE("20", "产线用户"),
    ;
    private String type;

    private String desc;

    public static LoginTypeEnum getEnumByType(String type) {
        for (LoginTypeEnum typeEnum : LoginTypeEnum.values()) {
            if (typeEnum.getType().equals(type)) {
                return typeEnum;
            }
        }
        return null;
    }

}
