package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 3514激光焊接其它参数信息
 * @author ljz
 * @date 2024/3/25 15:08
 */
@Data
public class LaserAutomationOtherDataEntity {

    @ApiModelProperty(value = "加工数目")
    private Integer workCount;

    @ApiModelProperty(value = "焊接速度")
    private Double vel;

    @ApiModelProperty(value = "空程速度")
    private Double jumpVel;

    @ApiModelProperty(value = "功率百分比")
    private Double powers;

    @ApiModelProperty(value = "波形号")
    private Integer waveform;

    @ApiModelProperty(value = "频率")
    private Double markHz;

    @ApiModelProperty(value = "占空比")
    private Double qpulseWidth;

    @ApiModelProperty(value = "开光延时")
    private Integer openDelay;

    @ApiModelProperty(value = "关光延时")
    private Integer closeDelay;

    @ApiModelProperty(value = "结束延时")
    private Integer endDelay;

    @ApiModelProperty(value = "拐角延时")
    private Integer turningDelay;

    @ApiModelProperty(value = "直线波形渐进时间")
    private Double[] listLineInX;

    @ApiModelProperty(value = "直线波形渐出时间")
    private Double[] listLineOutX;

    @ApiModelProperty(value = "直线波形渐进功率")
    private Double[] listLineInY;

    @ApiModelProperty(value = "直线波形渐出功率")
    private Double[] listLineOutY;

}

