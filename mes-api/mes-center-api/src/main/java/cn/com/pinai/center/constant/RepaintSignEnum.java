package cn.com.pinai.center.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@Getter
@AllArgsConstructor
public enum RepaintSignEnum {

    NORMAL(true, "正常"),
    REDRAW(false, "重绘");

    private Boolean code;
    private String descr;

    public static RepaintSignEnum getEnumByCode(Boolean code) {
        for (RepaintSignEnum enumItem : RepaintSignEnum.values()) {
            if (Objects.equals(enumItem.getCode(), code)) {
                return enumItem;
            }
        }
        return null;
    }

    public static String getDescByCode(Boolean code) {
        RepaintSignEnum enumByCode = getEnumByCode(code);
        return enumByCode == null ? StrUtil.EMPTY : enumByCode.getDescr();
    }

}
