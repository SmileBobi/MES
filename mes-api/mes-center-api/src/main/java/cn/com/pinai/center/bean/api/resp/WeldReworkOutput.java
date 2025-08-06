package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "焊接返工表")
public class WeldReworkOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "物料编码")
    @ExcelProperty(value = "物料编码", index = 0)
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    @ExcelProperty(value = "物料名称", index = 1)
    private String materialName;

    @ApiModelProperty(value = "产品序列号")
    @ExcelProperty(value = "产品序列号", index = 2)
    private String materialProductionCode;

    @ApiModelProperty(value = "替换点位")
    @ExcelProperty(value = "替换点位", index = 3)
    private String replaceDot;

    @ApiModelProperty(value = "替换DC")
    @ExcelProperty(value = "替换DC", index = 4)
    private String replaceDc;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "操作时间", index = 5)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "操作人")
    @ExcelProperty(value = "操作人", index = 6)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

}
