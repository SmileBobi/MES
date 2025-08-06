package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum EquipmentOperationResponseCode implements ResponseCode {

    EQUIPMENT_ALREADY_BOUND("当前已经机台%s已被绑定", 1),
    ;

    EquipmentOperationResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.EQUIPMENT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
