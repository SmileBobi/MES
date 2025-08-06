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
public class GaugeUpkeepItemsOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "保养项内容")
    @ExcelProperty(value = "保养项内容", index = 0)
    private String content;

    @ApiModelProperty(value = "SOP文件地址")
    @ExcelIgnore
    private String fileAddress;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 1)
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
    @ExcelProperty(value = "创建人", index = 2)
    private String createUserName;

    @ApiModelProperty(value = "更新人名称")
    private String updateUserName;

}