package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "扫码报工表")
public class ScanCodeReportOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "工单号")
    @ExcelProperty(value = "工单号", index = 0)
    private String orderId;

    @ApiModelProperty(value = "物料编码")
    @ExcelProperty(value = "物料编码", index = 1)
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    @ExcelProperty(value = "物料名称", index = 2)
    private String materialName;

    @ApiModelProperty(value = "产品序列号")
    @ExcelProperty(value = "产品序列号", index = 3)
    private String materialProductionCode;

    @ApiModelProperty(value = "操作人")
    @ExcelIgnore
    private String operationUser;

    @ApiModelProperty(value = "操作人名称")
    @ExcelIgnore
    private String operationUsername;

    @ApiModelProperty(value = "操作时间")
    @ExcelIgnore
    private Date operationTime;

    @ApiModelProperty(value = "报工时间")
    @ExcelProperty(value = "报工时间", index = 4)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "负责人")
    @ExcelProperty(value = "负责人", index = 5)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "箱号")
    @ExcelProperty(value = "箱号", index = 6)
    private String packageCode;

    @ApiModelProperty(value = "箱号流水")
    @ExcelProperty(value = "箱号流水", index = 7)
    private String packageNumber;

    @ApiModelProperty(value = "满箱数")
    @ExcelProperty(value = "满箱数", index = 8)
    private Integer packageCapacity;

    @ApiModelProperty(value = "客户")
    @ExcelProperty(value = "客户", index = 9)
    private String customId;

    @ApiModelProperty(value = "包装时间")
    @ExcelProperty(value = "包装时间", index = 10)
    private Date packageTime;

    @ApiModelProperty(value = "客户料号")
    @ExcelIgnore
    private String customMaterialNumber;

    @ApiModelProperty(value = "解绑标识")
    @ExcelIgnore
    private Integer unbindSign;

    @ApiModelProperty(value = "解绑状态")
    @ExcelProperty(value = "解绑状态",index = 11)
    private String unbindSignDesc;
}
