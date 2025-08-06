package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum ProductionOrderCode implements ResponseCode {

    ORDER_IS_NULL("订单 %s 不存在", 1),
    MACHINE_POSITIONING_PROCESS_ERROR("设备 %s 定位工序失败", 1),
    ORDER_DETAIL_ERROR("订单 %s 工序 %s 获取详情失败", 2),
    ;

    ProductionOrderCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.PRODUCTION_ORDER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
