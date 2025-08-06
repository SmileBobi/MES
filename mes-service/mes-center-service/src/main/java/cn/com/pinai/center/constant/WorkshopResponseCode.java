package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum WorkshopResponseCode implements ResponseCode {

    FACTORY_IS_NULL("工厂%s不存在", 1),
    WORKSHOP_REVIEW_SUCCESS("工厂%s已经审核成功", 1),
    DOWNSTREAM_MACHINE_TYPE_INFO("车间%s存在下游机种信息", 1),
    BATCH_UNTREATED("操作 %s 未处理", 1),
    WORKSHOP_IS_NULL("车间 %s 为空", 1),
    ;

    WorkshopResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.WORKSHOP.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
