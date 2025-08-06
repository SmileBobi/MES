package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 治/模具类别状态枚举
 */
@Getter
@AllArgsConstructor
public enum GaugeCategoryEnum {
    FIXTURE("1", "治具"),
    MOULD("2", "模具");

    private String type;

    private String desc;

    public static GaugeCategoryEnum getEnumByType(String type) {
        for (GaugeCategoryEnum reviewEnum : GaugeCategoryEnum.values()) {
            if (reviewEnum.getType().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByType(String type) {
        GaugeCategoryEnum typeEnum = getEnumByType(type);
        return typeEnum == null ? StrUtil.EMPTY : typeEnum.getDesc();
    }
}
