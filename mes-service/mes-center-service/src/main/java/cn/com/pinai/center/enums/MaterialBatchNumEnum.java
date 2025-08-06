package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MaterialBatchNumEnum {

    BATCH_1(1, "批次数为1"),
    BATCH_2(2, "批次数为2"),
    BATCH_3(3, "批次数为3"),
    BATCH_4(4, "批次数为4"),;

    private final Integer code;
    private final String desc;

    public static String getDescByCode(String code) {
        for (MaterialBatchNumEnum typeEnum : MaterialBatchNumEnum.values()) {
            if (typeEnum.getCode().equals(code)) {
                return typeEnum.getDesc();
            }
        }
        return null;
    }

}
