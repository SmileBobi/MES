package cn.com.pinai.core.constant;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 自定义开关枚举
 */
@Getter
@AllArgsConstructor
public enum CustomSwitchEnum {
    报工72H校验开关("报工72H校验开关", "1", "1-开，0-关"),
    设备复判("设备复判开关", "1", "1-开，0-关"),
    焊盘自动生成("焊盘自动生成开关", "1", "1-开，0-关"),
    FQC自动生成开关("FQC自动生成开关", "1", "1-开，0-关"),
    压合自动生成("压合自动生成开关", "1", "1-开，0-关"),;

    private String category;

    private String status;

    private String desc;

    public static CustomSwitchEnum getEnumByStatus(String status) {
        for (CustomSwitchEnum reviewEnum : CustomSwitchEnum.values()) {
            if (reviewEnum.getStatus().equals(status)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(String status) {
        CustomSwitchEnum statusEnum = getEnumByStatus(status);
        return statusEnum == null ? StrUtil.EMPTY : statusEnum.getDesc();
    }
}
