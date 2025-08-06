package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum WmsResponseCode implements ResponseCode {
    PACKAGE_IS_IN_WMS("该箱 %s 已进入wms库，不可转移", 1),
    TOKEN_IS_NOT_EXIST("未获取到token值", 0),
    ;

    WmsResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.EQUIPMENT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
