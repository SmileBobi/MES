package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "吸塑盒报工表返回参数")
public class BlisterBoxReportOutput{


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "单据编号")
    @ExcelProperty(value = "单据编号", index = 0)
    private String reportId;

    @ApiModelProperty(value = "原材料批次")
    @ExcelProperty(value = "原材料批次", index = 1)
    private String rawMaterialBatch;

    @ApiModelProperty(value = "产线ID")
    @ExcelProperty(value = "产线ID", index = 2)
    private String productionLineId;

    @ApiModelProperty(value = "产线名称")
    @ExcelProperty(value = "产线名称", index = 3)
    private String productionLineName;

    @ApiModelProperty(value = "设备ID")
    @ExcelProperty(value = "设备ID", index = 4)
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备名称", index = 5)
    private String equipmentName;

    @ApiModelProperty(value = "电阻值上限")
    @ExcelProperty(value = "电阻值上限", index = 6)
    private Double resistanceUpperLimit;

    @ApiModelProperty(value = "电阻值下限")
    @ExcelProperty(value = "电阻值下限", index = 7)
    private Double resistanceLowerLimit;

    @ApiModelProperty(value = "电阻值")
    @ExcelProperty(value = "电阻值", index = 8)
    private Double resistance;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelIgnore
    private Integer result;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelProperty(value = "报工结果", index = 9)
    private String resultDes;

    @ApiModelProperty(value = "操作人")
    @ExcelProperty(value = "操作人", index = 10)
    private String operationUserName;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "操作时间", index = 11)
    private Date operationTime;

    @ApiModelProperty(value = "创建时间")
    @ExcelIgnore
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

}