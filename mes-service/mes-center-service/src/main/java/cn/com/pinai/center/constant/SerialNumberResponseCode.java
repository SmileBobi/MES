package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum SerialNumberResponseCode implements ResponseCode {


    SERIAL_NUMBER_RULE_IS_NULL(" %s 成品料号对应编码规则不存在", 1),
    SERIAL_NUMBER_RULE_PRODUCT_TIME_IS_NULL("序列号编码规则生产日期为空，请先维护！", 0),
    SERIAL_NUMBER_RULE_SERIAL_NUMBER_DIGIT_IS_NULL("序列号编码规则流水号位数为空，请先维护！", 0),
    SERIAL_NUMBER_RULE_LINE_CLASS_IS_NULL("序列号编码规则生产线体班别为空，请先维护！", 0),
    SERIAL_NUMBER_RULE_ENCODING_TYPE_IS_NULL("序列号编码规则编码顺序为空，请先维护！", 0),
    MATERIAL_CONFIG_IS_NULL("该料号对应的喷码配置信息为空，请先维护！", 1),
    MATERIAL_CONFIG_IS_EXIST("该料号已存在喷码配置，请勿重复添加！", 1),
    RELAXATION_QUANTITY_IS_NULL("该 %s 订单的放宽量为空，请先维护！", 1),
    NOT_ALLOW_CODE("不允许生成喷码！", 0),
    MARKING_RECORD_IS_NULL("该 %s 序列号不存在", 1),
    MARKING_RECORD_INEFFECTIVE("该 %s 序列号已是未生效，无需重喷！", 1),
    EXPIRE_RESPRAY_SUCCESS("序列号为 %s 的记录，失效重喷成功", 1),
    EXPIRE_RESPRAY_FAIL("序列号为 %s 的记录，失效重喷成功", 1),
    EXPIRE_RESPRAY_NPI_FAIL("序列号为 %s 的订单，类型是NPI，失效重喷失败", 1),
    ;


    SerialNumberResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.REPORT.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
