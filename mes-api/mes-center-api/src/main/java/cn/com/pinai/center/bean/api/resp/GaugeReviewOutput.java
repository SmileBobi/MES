package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "返回参数")
public class GaugeReviewOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "单据编码", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "审核类别")
    @ExcelProperty(value = "审核类别", index = 2)
    private Integer reviewType;

    @ApiModelProperty(value = "审核状态:已审核、未审核")
    @ExcelProperty(value = "使用次数", index = 3)
    @ExcelIgnore
    private Integer status;


    @ApiModelProperty(value = "审核时间")
    @ExcelProperty(value = "审核时间", index = 4)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelProperty(value = "更新时间", index = 8)
    private Date updateTime;

    @ApiModelProperty(value = "审核人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;


}