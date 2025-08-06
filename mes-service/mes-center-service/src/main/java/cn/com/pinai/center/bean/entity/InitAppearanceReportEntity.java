package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 产品总检报告实体
 *
 * @author sw
 * @since 2022-07-31 10:50:23
 */
@Data
public class InitAppearanceReportEntity {

    @ApiModelProperty(value = "序列号", required = true)
    private String materialProductionCode;

    @ApiModelProperty(value = "设备编号", required = true)
    private String equipmentId;
}