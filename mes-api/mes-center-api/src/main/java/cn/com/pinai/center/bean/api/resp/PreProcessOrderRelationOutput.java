package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "前制程订单关联返回参数")
public class PreProcessOrderRelationOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Long id;

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "生产订单编码", index = 0)
    private String orderId;

    @ApiModelProperty(value = "前制程订单ID")
    @ExcelProperty(value = "前制程订单编码", index = 1)
    private String preProcessOrderId;

    @ApiModelProperty(value = "cu1标签")
    @ExcelProperty(value = "cu1", index = 2)
    private String cu1;

    @ApiModelProperty(value = "cu2标签")
    @ExcelProperty(value = "cu2", index = 3)
    private String cu2;

    @ApiModelProperty(value = "cu3标签")
    @ExcelProperty(value = "cu3", index = 4)
    private String cu3;

    @ApiModelProperty(value = "cu4标签")
    @ExcelProperty(value = "cu4", index = 5)
    private String cu4;

    @ApiModelProperty(value = "cu5标签")
    @ExcelProperty(value = "cu5", index = 6)
    private String cu5;

    @ApiModelProperty(value = "cu6标签")
    @ExcelProperty(value = "cu6", index = 7)
    private String cu6;

    @ApiModelProperty(value = "cu7标签")
    @ExcelProperty(value = "cu7", index = 8)
    private String cu7;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "绑定时间", index = 9)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelProperty(value = "负责人", index = 10)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

}