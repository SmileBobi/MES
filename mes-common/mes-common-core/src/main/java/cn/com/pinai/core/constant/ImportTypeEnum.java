package cn.com.pinai.core.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ImportTypeEnum {

    /**
     * 追加、新增
     */
    APPEND(0),
    /**
     * 覆盖
     */
    OVERRIDE(1);

    private final Integer type;

    public static ImportTypeEnum getEnumByType(Integer type) {
        for (ImportTypeEnum typeEnum : ImportTypeEnum.values()) {
            if (typeEnum.type.equals(type)) {
                return typeEnum;
            }
        }
        return null;
    }

}
