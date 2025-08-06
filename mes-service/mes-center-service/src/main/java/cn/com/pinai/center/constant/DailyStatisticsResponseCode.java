package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum DailyStatisticsResponseCode implements ResponseCode {

    MODELS_ATTENDANCE_EXISTED("机种 %s %s班 %tF%n 日考勤信息已存在", 3),
    MODELS_ATTENDANCE_NOT_EXISTED("单据 %s 不存在", 1),
    MODELS_ATTENDANCE_AUDITED("单据编号 %s 已审核", 1),
    MODELS_ATTENDANCE_AUDIT_CANCELED("单据编号 %s 未审核", 1),
    TARGET_YIELD_EXISTED("机种 %s %s班 %tF%n 日目标产量信息已存在", 3),
    TARGET_YIELD_NOT_EXISTED("单据 %s 不存在", 1),
    TARGET_YIELD_AUDITED("单据编号 %s 已审核", 1),
    TARGET_YIELD_AUDIT_CANCELED("单据编号 %s 未审核", 1),
    PRODUCTION_ERROR_NOT_EXISTED("单据 %s 不存在", 1),
    PRODUCTION_ERROR_AUDITED("单据编号 %s 已审核", 1),
    PRODUCTION_ERROR_AUDIT_CANCELED("单据编号 %s 未审核", 1),
    ;

    DailyStatisticsResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.DAILY_STATISTICS.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
