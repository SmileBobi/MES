package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum CodeRepaintResCode implements ResponseCode {

    CODE_EXIST("重喷序列号 %s 已存在", 1),
    CODE_NOT_MATCH("旧序列号对应物料编码 %s 是否和选中物料编码 %s 不相同", 2),
    CODE_NOT_EXIST("序列号 %s 不存在", 1),
    MATERIAL_CODE_NOT_MATCH("旧序列号对应物料编码 %s 和选中物料编码 %s 不一致", 2),
    IS_CODE_REPAINT(" %s 该序列号已进行过擦码重喷，不可多次重喷", 1),
    CODE_SAME("原序列号与重喷序列号不允许相同", 0),
    CODE_IS_NOT_EXIST("重喷旧序列号 %s 不存在", 1)
    ;


    CodeRepaintResCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
