package cn.com.pinai.center.enums;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum ProductionOrderResponseCode implements ResponseCode {

    ERROR("%s", 1),
    MATERIAL_IS_NULL("物料%s 信息为空", 1),
    PROCESS_ROUTE_IS_NULL("工艺路线 %s 信息为空", 1),
    MATERIAL_STATUS_FAIL("物料%s未审核", 1),
    ORDER_STATUS_SUCCESS("产品订单 %s 已审核", 1),
    MACHINE_TYPE_IS_NULL("机种%s 信息为空", 1),
    MACHINE_TYPE_STATUS_FAIL("机种%s未审核", 1),
    ORDER_IS_NOT_NULL("订单 %s 已存在", 1),
    ORDER_CAN_NOT_DELETE("订单 %s 状态已审核或完成数量不为0，不允许删除", 1)
    ;

    ProductionOrderResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.PRODUCTION_ORDER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
