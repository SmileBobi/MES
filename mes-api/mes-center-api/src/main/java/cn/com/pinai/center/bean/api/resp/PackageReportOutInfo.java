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
@ApiModel(value = "包装报工返参")
public class PackageReportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "物料工序报工ID")
    @ExcelProperty(value = "单据编码", index = 0)
    private String reportId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    @ExcelProperty(value = "序列号", index = 2)
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    @ExcelProperty(value = "料号", index = 3)
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编码", index = 1)
    private String orderId;

    @ApiModelProperty(value = "设备ID")
    @ExcelProperty(value = "报工设备编码", index = 5)
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备名称", index = 6)
    private String equipmentName;

    @ApiModelProperty(value = "机种")
    @ExcelProperty(value = "机种", index = 7)
    private String machineTypeName;

    @ApiModelProperty(value = "产线编码")
    @ExcelIgnore
    private String productionLineId;

    @ApiModelProperty(value = "产线名称")
    @ExcelProperty(value = "产线", index = 4)
    private String productionLineName;

    @ApiModelProperty(value = "工序编码")
    @ExcelIgnore
    private String procedureCode;

    @ApiModelProperty(value = "操作人")
    @ExcelIgnore
    private String operationUser;

    @ApiModelProperty(value = "操作人名称")
    @ExcelProperty(value = "负责人", index = 11)
    private String operationUsername;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "报工时间", index = 10)
    private Date operationTime;

    @ApiModelProperty(value = "报工类型")
    @ExcelIgnore
    private String reportType;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelIgnore
    private Integer result;

    @ApiModelProperty(value = "报工结果描述")
    @ExcelProperty(value = "结果", index = 8)
    private String resultDesc;

    @ApiModelProperty("包装箱号")
    @ExcelProperty(value = "包装箱号",index = 13)
    private String packageCode;

    @ApiModelProperty(value = "解绑标识")
    @ExcelIgnore
    private Boolean unbindSign;

    @ApiModelProperty(value = "解绑状态")
    @ExcelProperty(value = "解绑状态",index = 9)
    private String unbindSignDesc;

    @ApiModelProperty(value = "额外信息")
    @ExcelIgnore
    private String extraInfo;

    @ApiModelProperty(value = "创建时间")
    @ExcelIgnore
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "是否是尾箱")
    @ExcelIgnore
    private String isTrunk;

    @ApiModelProperty(value = "产品日期")
    @ExcelIgnore
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date productionDate;

    @ApiModelProperty(value = "重绘标识")
    @ExcelIgnore
    private Boolean repaintSign;

    @ApiModelProperty(value = "重绘标识")
    @ExcelProperty(value = "重绘标识",index = 12)
    private String repaintSignDesc;

}
