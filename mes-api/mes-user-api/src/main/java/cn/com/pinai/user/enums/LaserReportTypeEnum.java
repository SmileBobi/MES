package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 激光报工页面初始化枚举
 *
 * @author SW
 * @date 2022/7/31
 */
@Getter
@AllArgsConstructor
public enum LaserReportTypeEnum {
    FIXTURE("fixture", "治具报工初始化"),
    PRODUCTION_CODE("productionCode","序列号报工初始化");

    private String type;

    private String desc;

    public static LaserReportTypeEnum getEnumByType(String type) {
        for (LaserReportTypeEnum laserInitTypeEnum : LaserReportTypeEnum.values()) {
            if (laserInitTypeEnum.getType().equals(type)) {
                return laserInitTypeEnum;
            }
        }
        return null;
    }
}
