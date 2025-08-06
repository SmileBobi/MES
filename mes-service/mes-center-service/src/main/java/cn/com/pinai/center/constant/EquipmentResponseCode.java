package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum EquipmentResponseCode implements ResponseCode {
    PRODUCTION_IS_NULL("产线 %s 不存在", 1),
    CHECK_TYPE_INCORRECT("校验类型不正确", 0),
    EQUIPMENT_NO_REVIEW("设备未审核", 0),
    EQUIPMENT_NO_EXIST("该设备不存在", 0),
    EQUIPMENT_EXIST("该设备 %s 已存在", 1),
    DELETE_REVIEW("设备%s 已审核不允许删除！", 1),
    EQUIPMENT_ID_NO_EXIST("设备 %s 不存在", 0),
    ;

    EquipmentResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.EQUIPMENT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
