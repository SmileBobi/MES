package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * @author linpl
 */
@Data
public class WmsPackageInventoryEntity{

    /** 箱号编码 */
    @ApiModelProperty(name = "packageCode" , value = "箱号编码")
    private String packageCode;

    /**
     * 数量
     */
    @ApiModelProperty(name = "quantity", value = "产品数量")
    private Integer quantity;

    /**
     * 批次号
     */
    @ApiModelProperty(name = "batchNumber", value = "批次号")
    private String batchNumber;

}
