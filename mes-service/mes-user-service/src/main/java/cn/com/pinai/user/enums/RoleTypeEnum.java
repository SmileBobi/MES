package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum RoleTypeEnum {

    COMMON(1, "不需要选择机台"),
    PRODUCT_LINE(2, "需要选择机台"),
    ;
    private Integer type;

    private String desc;

    public static RoleTypeEnum getEnumByType(Integer type) {
        for (RoleTypeEnum typeEnum : RoleTypeEnum.values()) {
            if (type.equals(typeEnum.getType())) {
                return typeEnum;
            }
        }
        return null;
    }

}
