package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum MachineTypeResponseCode implements ResponseCode {

    WORKSHOP_IS_NULL("车间%s不存在", 1),
    MACHINE_TYPE_IS_NULL("机种%s不存在", 1),
    MACHINE_TYPE_IS_EXISTS("机种%s已存在", 1),
    ;

    MachineTypeResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.WORKSHOP.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
