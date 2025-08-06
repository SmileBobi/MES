package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * 产品激光焊接报告实体
 *
 * @author sw
 * @since 2022-07-31 10:50:23
 */
@Data
public class InitLaserReportEntity{


    @ApiModelProperty(value = "订单编号", required = true)
    private String initType;

    @ApiModelProperty(value = "磨具编号", required = true)
    private String abrasivesCode;

    @ApiModelProperty(value = "序列号", required = true)
    private String materialProductionCode;

    @ApiModelProperty(value = "设备编号", required = true)
    private String equipmentId;
}