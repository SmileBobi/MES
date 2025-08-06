package cn.com.pinai.center.enums;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.models.auth.In;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 产品订单关闭枚举
 *
 * @author pinai
 * @date 2021/12/28
 */
@Getter
@AllArgsConstructor
public enum EquipmentBindStatusEnum {
    YES(1, "已绑定"),
    NO(2, "未绑定"),
    ;
    private Integer status;

    private String desc;

    public static EquipmentBindStatusEnum getEnumByType(Integer type) {
        for (EquipmentBindStatusEnum reviewEnum : EquipmentBindStatusEnum.values()) {
            if (reviewEnum.getStatus().equals(type)) {
                return reviewEnum;
            }
        }
        return null;
    }

    public static String getDescByStatus(Integer status) {
        EquipmentBindStatusEnum statusEnum = EquipmentBindStatusEnum.getEnumByType(status);
        if (ObjectUtil.isNotNull(statusEnum)) {
            return statusEnum.getDesc();
        }
        return StrUtil.EMPTY;
    }
}
