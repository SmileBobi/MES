package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ProcessRouteImportEntity extends ObjectEntity {

    @ApiModelProperty(value = "工艺路线名称")
    private String name;

    @ApiModelProperty(value = "物料编码")
    private String materialCode;
    @ApiModelProperty("工序数")
    private Integer stepNum;

    @ApiModelProperty("工序")
    private String workProcedure;

    @ApiModelProperty("工序序号")
    private Integer serialNum;

    @ApiModelProperty("前道工序")
    private Integer previousProcess;

}
