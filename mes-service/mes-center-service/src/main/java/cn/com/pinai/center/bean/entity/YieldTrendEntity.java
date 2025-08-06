package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 良利率趋势实体类
 * @author sw
 * @date 2024/7/31 11:29
 */
@Data
public class YieldTrendEntity {

    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "工序编码")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "良品数")
    private Integer okNum;

    @ApiModelProperty(value = "不良品数")
    private Integer ngNum;

    @ApiModelProperty(value = "良率")
    private BigDecimal yield;

    @ApiModelProperty(value = "列表展示日期")
    private String date;

    @ApiModelProperty(value = "横轴展示日期")
    private String horizontalAxisDate;

}
