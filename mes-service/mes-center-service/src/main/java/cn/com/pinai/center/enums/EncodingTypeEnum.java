package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 编码顺序枚举
 * @author ljzhong
 * @create 2024/9/4
 */
@Getter
@AllArgsConstructor
public enum EncodingTypeEnum {

    ONE("1", "机种代码+Bus厂商+Flex厂商+TCO厂商+Rev+生产日期+线体班别+流水号"),
    TWO("2", "机种代码+Bus厂商+TCO厂商+生产日期+线体班别+流水号"),
    THREE("3", "机种代码+Bus厂商+TCO厂商+生产日期+线体班别+流水号+Rev");

    private String type;

    private String desc;

    public static EncodingTypeEnum getEnumByType(String type) {
        for (EncodingTypeEnum typeEnum : EncodingTypeEnum.values()) {
            if (typeEnum.getType().equals(type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
