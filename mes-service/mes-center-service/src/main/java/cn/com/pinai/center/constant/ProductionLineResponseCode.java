package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum ProductionLineResponseCode implements ResponseCode {

    PRODUCTION_LINE_IS_NULL("产线%s不存在", 1),
    MACHINE_TYPE_IS_NULL("机种%s不存在", 1),
    PRODUCTION_LINE_ALREADY_REVIEW_SUCCESS("产线 %s 已经审核", 1),
    ;

    ProductionLineResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.WORKSHOP.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
