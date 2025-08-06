package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ControlRuleResponseCode implements ResponseCode {

    PROCESS_ROUTE_NOT_EXISTS("该物料 %s 工艺路线不存在，请检查!", 0),
    WORK_PROCEDURE_NOT_EXISTS("该物料工艺路线的 %s 工序不存在，请检查!", 0),
    SIZE_CONTROL_RULE_ID_EXISTS("该尺寸管控规则已存在", 0),
    PULL_CONTROL_RULE_ID_EXISTS("该拉力管控规则已存在", 0);


    private int initCode = 0;

    ControlRuleResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.Label.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
