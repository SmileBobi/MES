package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum MaintenancePersonnelResCode implements ResponseCode {

    ID_EXIST("检修人员编号 %s 已存在", 1)
    ;


    MaintenancePersonnelResCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
