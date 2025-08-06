package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 治具类别状态枚举
 * 审查
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum GaugeTypeEnum {
    REPORT("1", "报工治具"),
    NO_REPORT("2", "非报工治具");

    private String type;

    private String desc;

    public static GaugeTypeEnum getEnumByType(String type) {
        for (GaugeTypeEnum reviewEnum : GaugeTypeEnum.values()) {
            if (reviewEnum.getType().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByType(String type) {
        GaugeTypeEnum typeEnum = getEnumByType(type);
        return typeEnum == null ? StrUtil.EMPTY : typeEnum.getDesc();
    }
}
