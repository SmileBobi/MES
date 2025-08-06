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
public enum BoxNumberManageResponseCode implements ResponseCode {
    NOT_MODIFY_TO_STANDARD("该箱中存在 %s 个日期物料，不可修改至标准！", 0),
    NOT_MODIFY_DATE("该箱中存在 %s 个日期物料，不可修改小于 %s 个日期！", 0),
    BOX_NUMBER_NOT_EXISTED("数据异常，箱号 %s 不存在！", 0),
    BOX_NUMBER_IS_UNBIND("箱号 %s 已解绑，不可重复解绑！", 0),
    PRODUCT_NOT_EXISTS("箱号 %s 未查询到绑定的报工产品，无法解绑！", 0),
    ORDER_NOT_EXISTS("箱号 %s 未查询到绑定的订单，无法解绑！", 0),
    WORK_PROCEDURE_NOT_EXISTS("箱号 %s 未查询到绑定的工序，无法解绑！", 0),
    WORK_PROCEDURE_ERROR("工序 %s 异常，未定位到当前工序，无法解绑！", 0),
    REPORT_ENTITY_NOT_EXISTED("箱号 %s 未查询到绑定的报工数据！", 0),
    REPORT_TYPE_ERROR("报工类型识别异常！", 0),;

    BoxNumberManageResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.USER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
