package cn.com.pinai.center.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 管理层看板类型枚举
 *
 * @author pinai
 * @date 2022/1/17
 */
@Getter
@AllArgsConstructor
public enum ManageKanbanTypeEnum {
    MODEL_OUTPUT_HANDLE("modelOutputHandle", "机种产量处理"),
    PRODUCT_OUTPUT_HANDLE("productOutputHandle", "产品产量处理"),
    MODEL_OUTPUT_TREND_HANDLE("modelOutputTrendHandle", "产品产量趋势处理"),
    EQUIPMENT_DOWNTIME_HANDLE("equipmentDowntimeHandle", "设备宕机次数处理"),
    ACHIEVEMENT_RATE_HANDLE("achievementRateHandle", "产品达成率处理"),
    ACHIEVEMENT_RATE_TREND_HANDLE("achievementRateTrendHandle", "产品达成率趋势处理"),
    POOR_HANDLE("poorHandle", "机种不良处理"),
    ;

    private String type;

    private String desc;

    public static ManageKanbanTypeEnum getEnumByType(String type) {
        for (ManageKanbanTypeEnum checkTypeEnum : ManageKanbanTypeEnum.values()) {
            if (checkTypeEnum.getType().equals(type)) {
                return checkTypeEnum;
            }
        }
        return null;
    }
}
