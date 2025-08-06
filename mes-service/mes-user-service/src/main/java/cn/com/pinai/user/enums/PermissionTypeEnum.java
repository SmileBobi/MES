package cn.com.pinai.user.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum PermissionTypeEnum {

    CONTENTS("0", "目录"),
    MENU("1", "菜单"),
    BUTTON("2", "按钮"),
    LINK("3", "链接");

    private String type;
    private String desc;

    public static PermissionTypeEnum getEnumByType(String type) {
        for (PermissionTypeEnum typeEnum : PermissionTypeEnum.values()) {
            if (typeEnum.getType().equals(typeEnum.getType())) {
                return typeEnum;
            }
        }
        return null;
    }
}
