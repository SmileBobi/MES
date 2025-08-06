package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author MI
 */
@Data
@ApiModel("物料信息返回信息")
public class ItemDto {
    @ApiModelProperty(value = "料号")
    private String m_code;
    @ApiModelProperty(value = "物料名称")
    private String m_name;
    @ApiModelProperty(value = "规格")
    private String m_sPECS;
    @ApiModelProperty(value = "参考料号1")
    private String m_code1;
    @ApiModelProperty(value = "创建人")
    private String m_createdBy;
    @ApiModelProperty(value = "单位")
    private CostUom m_costUOM;

}
