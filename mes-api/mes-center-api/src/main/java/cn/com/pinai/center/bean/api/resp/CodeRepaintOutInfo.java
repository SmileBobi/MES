package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "序列号重绘表返回参数")
public class CodeRepaintOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelProperty(value = "序列号", index = 0)
    private Integer id;

    @ApiModelProperty(value = "订单号")
    @ExcelProperty(value = "订单号", index = 1)
    private String orderId;

    @ApiModelProperty(value = "料号")
    @ExcelProperty(value = "料号", index = 2)
    private String materialCode;

    @ApiModelProperty(value = "旧序列号")
    @ExcelProperty(value = "原序列号", index = 3)
    private String oldProductionCode;

    @ApiModelProperty(value = "新序列号")
    @ExcelProperty(value = "新序列号", index = 4)
    private String newProductionCode;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 5)
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    @ExcelProperty(value = "创建人", index = 6)
    private String createUser;

    /**
     * 保留至工序编码
     */
    @ExcelIgnore
    private String keepWorkProcedureCode;

    /**
     * 保留至工序名称
     */
    @ApiModelProperty(value = "保留至工序名称")
    @ExcelProperty(value = "保留至工序", index = 7)
    private String keepWorkProcedureName;

    @ApiModelProperty(value = "可重绘标识【1-可重绘;0-不可】")
    @ExcelIgnore
    private Integer isRepaint;

    @ApiModelProperty(value = "可重绘标识【1-可重绘;0-不可】")
    @ExcelProperty(value = "可否重绘", index = 8)
    private String isRepaintDesc;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;


}
