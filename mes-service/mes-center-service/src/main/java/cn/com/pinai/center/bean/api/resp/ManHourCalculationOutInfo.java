package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 工时详情
 */
@Data
public class ManHourCalculationOutInfo {
    /** 工序code */
    @ApiModelProperty(name = "workProcedureCode" , value = "工序code")
    private String workProcedureCode;

    /** 工序名称 */
    @ApiModelProperty(name = "workProcedureName" , value = "工序名称")
    private String workProcedureName;

    /** 工艺路线编号 */
    @ApiModelProperty(name = "processCode" , value = "工艺路线编号")
    private String processCode;

    /** 序号 */
    @ApiModelProperty(name = "serialNum" , value = "序号")
    private Integer serialNum;

    /** 标准工时 */
    @ApiModelProperty(name = "manHourNum" , value = "标准工时")
    private Long manHourNum;

    /** 标准产能 */
    @ApiModelProperty(name = "capacityNum" , value = "标准产能")
    private Long capacityNum;

    @ApiModelProperty(name = "manPower" , value = "标准人力")
    private BigDecimal manPower;

}
