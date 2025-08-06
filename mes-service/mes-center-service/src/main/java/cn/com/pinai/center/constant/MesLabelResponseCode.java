package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MesLabelResponseCode implements ResponseCode {

    CUSTOM_ID_EXISTS("客户编码已存在", 0),
    CUSTOM_NOT_DELETE("该客户编码下存在客户物料对照关系，无法删除！", 0),
    CUSTOM_NOT_CANCEL_AUDIT("该客户编码下存在客户物料对照关系，不可反审核！", 0),
    CUSTOM_MATERIAL_COMPARISON_NOTEXISTS("客户对应的厂内料号不存在，请先添加客户物料对照信息！", 2),
    CUSTOM_MATERIAL_COMPARISON_EXISTS("客户对应的厂内料号已存在", 2),
    MATERIAL_CUSTOM_COMPARISON_EXISTS("该厂内料号已对应其他客户编码，请重新选择厂内料号！", 2),
    CUSTOM_LABEL_TYPE_EXISTS("客户对应的标签已存在", 2),
    PACKAGE_LABEL_EXISTS("当前校验信息已存在", 2),
    PACKAGE_LABEL_DIFFERENT("外箱标签与内箱标签不一致，请确认！",2),
    PACKAGE_MATERIALCODE_DIFFERENT("包装箱号及物料对应厂内料号不一致，请检查！",2),
    PACKAGE_SERIALNUMBER_DIFFERENT("该序列号与箱号编码不一致，请检查！",2),
    SERIAL_NUMBER_NO_PASS("该序列号包装未过站，请检查！",2),
    CUSTOM_LABEL_CODE_RULE_ID_EXISTS("该客户编码 %s 规则已存在", 1),
    CUSTOM_LABEL_CODE_RULE_ID_NOT_EXISTS("该客户编码 %s 规则不存在", 1);


    private int initCode = 0;

    MesLabelResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.Label.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

    }
