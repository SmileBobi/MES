package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author MI
 */
@Data
@ApiModel("物料信息Vo")
public class ItemMaster {
    @ApiModelProperty(value = "物料编码")
    private String Code;
}
