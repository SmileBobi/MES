package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "前制程追溯")
public class ProcessConditionDataBackOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "设备ID")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "产线编码")
    private String productionLineId;

    @ApiModelProperty(value = "产线名称")
    private String productionLineName;

    @ApiModelProperty("治具编码")
    private String gaugeCode;

    @ApiModelProperty("PI正膜标签")
    private String piPositiveLabel;

    @ApiModelProperty("PI反膜标签")
    private String piNegativeLabel;

    @ApiModelProperty("周转标签")
    private String turnoverLabel;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

}
