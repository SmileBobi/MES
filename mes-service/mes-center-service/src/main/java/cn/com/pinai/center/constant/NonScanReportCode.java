package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum NonScanReportCode implements ResponseCode {

    OK_GT_SWITCH_TO("OK数量不能大于转入数量", 0),
    GAUGE_NEEDED("激光电焊需录入至少一个治具信息", 0),
    GAUGE_NOT_EXIST("治具编号 %s 不存在", 1),
    GAUGE_IN_UPKEEP("治具编号 %s 保养中", 1)
    ;


    NonScanReportCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
