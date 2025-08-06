package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum MaterialFirmResponseCode implements ResponseCode {

    DATA_IS_EXIST("该对应关系已存在!", 0),
    ;

    MaterialFirmResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.USER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
