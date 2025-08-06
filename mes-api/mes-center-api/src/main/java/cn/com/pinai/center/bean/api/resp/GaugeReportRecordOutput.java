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
public class GaugeReportRecordOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "单据编码", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "报工次数")
    @ExcelProperty(value = "报工次数", index = 2)
    private Long reportCount;

    @ApiModelProperty(value = "使用次数")
    @ExcelProperty(value = "使用次数", index = 3)
    private Long useCount;

    @ApiModelProperty(value = "治/模具类别")
    @ExcelIgnore
    private String category;

    @ApiModelProperty(value = "治/模具类别")
    @ExcelProperty(value = "治/模具类别", index = 4)
    private String categoryDesc;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 5)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelProperty(value = "更新时间", index = 6)
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "创建人名称")
    @ExcelProperty(value = "创建人", index = 7)
    private String createUserName;

    @ApiModelProperty(value = "更新人名称")
    @ExcelProperty(value = "更新人", index = 8)
    private String updateUserName;

}