package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 订单请求参数
 * @author MI
 */
@Data
@ApiModel("生产订单查询Vo")
public class OrderVo {
    @ApiModelProperty(value = "生产订单单号")
    private String DocNo;
}
