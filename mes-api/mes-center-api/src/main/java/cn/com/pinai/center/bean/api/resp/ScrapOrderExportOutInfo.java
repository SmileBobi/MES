package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(value = "不良记录返参")
public class ScrapOrderExportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    @ExcelProperty(value = "SN", index = 0)
    private String materialProductionCode;

    @ApiModelProperty(value = "机种编号")
    @ExcelProperty(value = "机种", index = 1)
    private String machineTypeId;

    @ApiModelProperty(value = "成品料号")
    @ExcelProperty(value = "成品料号", index = 2)
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "工单号", index = 3)
    private String orderId;

    @ApiModelProperty(value = "序号")
    @ExcelProperty(value = "No", index = 4)
    private Integer serialNum;

    @ApiModelProperty(value = "物料编码")
    @ExcelProperty(value = "物料编码", index = 5)
    private String tcoMaterialCode;

    @ApiModelProperty(value = "物料名称")
    @ExcelProperty(value = "物料名称", index = 6)
    private String tcoMaterialName;

    @ApiModelProperty(value = "用量")
    @ExcelProperty(value = "用量", index = 7)
    private BigDecimal dosage;

    @ApiModelProperty(value = "单位")
    @ExcelProperty(value = "单位", index = 8)
    private String company;

    @ApiModelProperty(value = "异常编码")
    @ExcelIgnore
    private String errorCode;

    @ApiModelProperty(value = "异常原因")
    @ExcelProperty(value = "异常原因", index = 9)
    private String errorReason;

}
