package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "喷码配置表返回参数")
public class SerialNumberMarkingConfigOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "料号")
    @ExcelProperty(value = "料号", index = 0)
    private String materialCode;

    @ApiModelProperty(value = "明码前缀")
    @ExcelProperty(value = "明码前缀", index = 1)
    private String plainCodePre;

    @ApiModelProperty(value = "类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)")
    @ExcelProperty(value = "类别", index = 2)
    private String category;

    @ApiModelProperty(value = "生产日期(类型有yyMMdd、yMMdd、ywwd)")
    @ExcelProperty(value = "生产日期", index = 3)
    private String productTime;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 4)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelProperty(value = "更新时间", index = 5)
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelProperty(value = "创建人", index = 6)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

}