package cn.com.pinai.user.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@Getter
@AllArgsConstructor
public enum OkNgEnum {

    OK(1, "OK"),
    NG(0, "NG");

    private Integer code;
    private String desc;

    public static OkNgEnum getEnumByCode(Integer code) {
        for (OkNgEnum enumItem : OkNgEnum.values()) {
            if (Objects.equals(enumItem.getCode(), code)) {
                return enumItem;
            }
        }
        return null;
    }

    public static OkNgEnum getEnumByDescr(String descr) {
        for (OkNgEnum enumItem : OkNgEnum.values()) {
            if (Objects.equals(enumItem.getDesc(), descr)) {
                return enumItem;
            }
        }
        return null;
    }

    public static String getDescByCode(Integer code) {
        OkNgEnum enumByCode = getEnumByCode(code);
        return enumByCode == null ? StrUtil.EMPTY : enumByCode.getDesc();
    }

    public static String getCodeByDesc(String descr) {
        OkNgEnum enumByCode = getEnumByDescr(descr);
        return enumByCode == null ? StrUtil.EMPTY : enumByCode.getDesc();
    }
}
