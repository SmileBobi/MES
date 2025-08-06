package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ShiftTypeEnum {

    SHIFT_A("A", "A班"),
    SHIFT_B("B", "B班");

    private final String code;
    private final String descr;

    public static String getDescrByCode(String code) {
        for (ShiftTypeEnum typeEnum : ShiftTypeEnum.values()) {
            if (typeEnum.getCode().equals(code)) {
                return typeEnum.getDescr();
            }
        }
        return null;
    }

}
