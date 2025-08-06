package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum AndonResCode implements ResponseCode {

    NOT_IN_STATUS("该机器未处于 %s 状态", 1),
    PERSONAL_NOT_EXIST("账号 %s 不存在或没有权限", 1),
    ALARM_EXIST("设备 %s 故障代码 %s 已存在", 2),
    IN_CURRENT_STATUS("设备 %s 已处于 %s 状态，请勿重复发起", 2)
    ;


    AndonResCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
