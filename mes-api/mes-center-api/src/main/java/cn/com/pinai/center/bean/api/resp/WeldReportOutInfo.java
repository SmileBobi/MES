package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "焊接报工返参")
public class WeldReportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "物料工序报工ID")
    @ExcelProperty(value = "单据编码", index = 0)
    private String reportId;

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编码", index = 1)
    private String orderId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    @ExcelProperty(value = "序列号", index = 2)
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    @ExcelProperty(value = "料号", index = 3)
    private String materialCode;

    @ApiModelProperty(value = "额外信息")
    @ExcelProperty(value = "模具编号", index = 4)
    private String extraInfo;

    @ApiModelProperty(value = "产线名称")
    @ExcelProperty(value = "产线", index = 5)
    private String productionLineName;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备", index = 6)
    private String equipmentName;

    @ApiModelProperty(value = "解绑标识")
    @ExcelIgnore
    private Boolean unbindSign;

    @ApiModelProperty(value = "解绑状态")
    @ExcelProperty(value = "解绑状态",index = 7)
    private String unbindSignDesc;

    @ApiModelProperty(value = "报工结果描述")
    @ExcelProperty(value = "结果", index = 8)
    private String resultDesc;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "报工时间", index = 9)
    private Date operationTime;

    @ApiModelProperty(value = "操作人名称")
    @ExcelProperty(value = "负责人", index = 10)
    private String operationUsername;

    @ApiModelProperty(value = "原材料批次号1")
    @ExcelProperty(value = "原材料批次号(TCO LOT)", index = 11)
    private String tcoLot1;

    @ApiModelProperty(value = "原材料批次号2")
    @ExcelProperty(value = "原材料批次号(TCO LOT)", index = 12)
    private String tcoLot2;

    @ApiModelProperty(value = "原材料批次号3")
    @ExcelProperty(value = "原材料批次号(TCO LOT)", index = 13)
    private String tcoLot3;

    @ApiModelProperty(value = "原材料批次号4")
    @ExcelProperty(value = "原材料批次号(TCO LOT)", index = 14)
    private String tcoLot4;

    @ApiModelProperty(value = "原材料批次号5")
    @ExcelIgnore
    private String tcoLot5;

    @ApiModelProperty(value = "原材料批次号6")
    @ExcelIgnore
    private String tcoLot6;

    @ApiModelProperty(value = "设备ID")
    @ExcelIgnore
    private String equipmentId;

    @ApiModelProperty(value = "产线编码")
    @ExcelIgnore
    private String productionLineId;

    @ApiModelProperty(value = "工序编码")
    @ExcelIgnore
    private String procedureCode;

    @ApiModelProperty(value = "操作人")
    @ExcelIgnore
    private String operationUser;

    @ApiModelProperty(value = "报工类型")
    @ExcelIgnore
    private String reportType;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @ExcelIgnore
    private Integer result;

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

    @ApiModelProperty(value = "cu1标签")
    @ExcelProperty(value = "Cu1", index = 15)
    private String cu1;

    @ApiModelProperty(value = "cu2标签")
    @ExcelProperty(value = "Cu2", index = 16)
    private String cu2;

    @ApiModelProperty(value = "cu3标签")
    @ExcelProperty(value = "Cu3", index = 17)
    private String cu3;

    @ApiModelProperty(value = "cu4标签")
    @ExcelProperty(value = "Cu4", index = 18)
    private String cu4;

    @ApiModelProperty(value = "cu5标签")
    @ExcelProperty(value = "Cu5", index = 19)
    private String cu5;

    @ApiModelProperty(value = "cu6标签")
    @ExcelProperty(value = "Cu6", index = 20)
    private String cu6;

    @ApiModelProperty(value = "cu7标签")
    @ExcelProperty(value = "Cu7", index = 21)
    private String cu7;

}
