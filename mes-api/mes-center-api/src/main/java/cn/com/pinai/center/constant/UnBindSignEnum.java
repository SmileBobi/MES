package cn.com.pinai.center.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@Getter
@AllArgsConstructor
public enum UnBindSignEnum {

    BIND_SIGN_ENUM(true, "绑定"),
    UN_BIND_SIGN_ENUM(false, "解除绑定");

    private Boolean code;
    private String descr;

    public static UnBindSignEnum getEnumByCode(Boolean code) {
        for (UnBindSignEnum enumItem : UnBindSignEnum.values()) {
            if (Objects.equals(enumItem.getCode(), code)) {
                return enumItem;
            }
        }
        return null;
    }

    public static String getDescByCode(Boolean code) {
        UnBindSignEnum enumByCode = getEnumByCode(code);
        return enumByCode == null ? StrUtil.EMPTY : enumByCode.getDescr();
    }

}
