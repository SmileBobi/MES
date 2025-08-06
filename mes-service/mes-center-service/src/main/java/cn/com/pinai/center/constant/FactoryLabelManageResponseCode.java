package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

/**
 * [箱号状态管理]
 *
 * @author ljzhong
 * @date 2022/08/30/9:25
 */
@Getter
public enum FactoryLabelManageResponseCode implements ResponseCode {
    CUSTOM_MATERIAL_NOT_EXIST("客户物料对照关系不存在，请检查！", 0),
    NOT_MATCH("客户料号和厂内料号不匹配，请检查！", 0),
    EXIST("该厂内条码已扫过，请检查！", 0),
    REEL_CODE_EXIST("该卷盘号已扫过，请检查！", 0),
    CUSTOM_MATERIAL_CODE_CORRECT("客户料号未找到，请检查PN+Rev/客户二维码/栈板二维码规则是否正确！", 0),
    FACTORY_LABEL_NOT_REPORT("该厂内条码错误，请检查！", 0),
    PACKAGE_LOCK("箱号已锁定不允许出货",0),
    MORE_TOTAL("本次发货量( %s ) + 已发货数量超出今日发货量",1),
    //存在带T的序列号
    T_SERIAL_NUMBER("存在末尾带T的序列号，请检查！",0),
    ;

    FactoryLabelManageResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.USER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
