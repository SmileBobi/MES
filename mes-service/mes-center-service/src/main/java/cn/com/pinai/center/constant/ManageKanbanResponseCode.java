package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum ManageKanbanResponseCode implements ResponseCode {

    MANAGE_KANBAN_EXISTED("管理层看板数据已存在，用户 %s 不可重复创建", 1),
    MODEL_OUTPUT_HANDLE_ERROR("机种产量处理失败", 1),
    PRODUCT_OUTPUT_HANDLE_ERROR("产品产量处理失败", 1),
    MODEL_OUTPUT_TREND_HANDLE_ERROR("产品产量趋势处理失败", 1),
    EQUIPMENT_DOWNTIME_HANDLE_ERROR("设备宕机次数处理失败", 1),
    ACHIEVEMENT_RATE_HANDLE_ERROR("产品达成率处理失败", 1),
    ACHIEVEMENT_RATE_TREND_HANDLE_ERROR("产品达成率趋势处理失败", 1),
    POOR_HANDLE_ERROR("机种不良处理失败", 1),
    CALENDAR_TIME_ERROR("日历时间不合规,最多可选择31天，最少选择2天", 1),
    MACHINE_TYPE_ID_IS_NOT_NULL("机种不能为空",1)
    ;

    ManageKanbanResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.GAUGE.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
