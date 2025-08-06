package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author MI
 */
@Data
@ApiModel("客户查询Vo")
public class CustomerVo extends OrgVo {
    @ApiModelProperty(value = "客户编码")
    private String Code;
}
