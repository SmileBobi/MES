package cn.com.pinai.center.constant;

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
    private String descr;

    public static OkNgEnum getEnumByCode(Integer code) {
        for (OkNgEnum enumItem : OkNgEnum.values()) {
            if (Objects.equals(enumItem.getCode(), code)) {
                return enumItem;
            }
        }
        return null;
    }

    public static String getDescByCode(Integer code) {
        OkNgEnum enumByCode = getEnumByCode(code);
        return enumByCode == null ? StrUtil.EMPTY : enumByCode.getDescr();
    }

}
