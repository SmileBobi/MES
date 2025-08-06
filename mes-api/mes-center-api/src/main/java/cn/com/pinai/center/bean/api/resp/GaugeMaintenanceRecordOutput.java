package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "返回参数")
public class GaugeMaintenanceRecordOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "治具编号", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "维修项内容")
    @ExcelProperty(value = "维修项内容", index = 2)
    private String content;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 3)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "创建人名称")
    @ExcelProperty(value = "创建人", index = 4)
    private String createUserName;

    @ApiModelProperty(value = "更新人名称")
    private String updateUserName;

    @ApiModelProperty(value = "结果")
    @ExcelIgnore
    private String result;

    @ApiModelProperty(value = "结果详情")
    @ExcelProperty(value = "结果", index = 5)
    private String resultDesc;

    @ApiModelProperty(value = "委托申请单文件地址")
    private String entrustFileUrl;

    @ApiModelProperty(value = "首检报告文件地址")
    private String firstInspectionFileUrl;
}