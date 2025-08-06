package cn.com.pinai.center.enums;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 设备异常类型枚举
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum EquipmentWarningTypeEnum {
    TYPE_0(0, "PLC"),
    TYPE_1(1, "上位机"),
    TYPE_2(2, "MES"),
    TYPE_3(3, "人工上报"),
    TYPE_4(4, "其他");
    private Integer status;

    private String desc;

    public static EquipmentWarningTypeEnum getEnumByType(Integer type) {
        for (EquipmentWarningTypeEnum reviewEnum : EquipmentWarningTypeEnum.values()) {
            if (reviewEnum.getStatus().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        EquipmentWarningTypeEnum statusEnum = EquipmentWarningTypeEnum.getEnumByType(status);
        if (ObjectUtil.isNotNull(statusEnum)) {
            return statusEnum.getDesc();
        }
        return StrUtil.EMPTY;
    }
}
