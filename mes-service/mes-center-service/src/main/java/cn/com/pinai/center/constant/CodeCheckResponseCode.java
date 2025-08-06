package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum CodeCheckResponseCode implements ResponseCode {
    MATERIAL_CODE_EXIST("该料号 %s 已存在", 1),
    ;

    CodeCheckResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.EQUIPMENT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
