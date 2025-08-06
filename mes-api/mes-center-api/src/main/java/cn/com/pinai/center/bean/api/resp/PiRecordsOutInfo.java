package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "冲Pi记录信息")
public class PiRecordsOutInfo extends CommonOutput {

    @ExcelIgnore
    private Long id;

    @ApiModelProperty("订单ID")
    @ExcelProperty(value = "订单编号", index = 0)
    private String orderId;

    @ApiModelProperty("物料编码")
    @ExcelProperty(value = "物料编码", index = 1)
    private String materialCode;

    @ApiModelProperty("设备编码")
    @ExcelProperty(value = "设备编码", index = 2)
    private String deviceCode;

    @ApiModelProperty("治具编码")
    @ExcelProperty(value = "治具编码", index = 3)
    private String gaugeCode;

    @ApiModelProperty("产线")
    @ExcelProperty(value = "产线", index = 4)
    private String productionLine;

    @ApiModelProperty("原料标签")
    @ExcelProperty(value = "原料标签", index = 5)
    private String materialLabel;

    @ApiModelProperty("原料料号")
    @ExcelProperty(value = "原料料号", index = 6)
    private String rawMaterialCode;

    @ApiModelProperty("原料批次")
    @ExcelProperty(value = "原料批次", index = 7)
    private String rawMaterialBatch;

    @ApiModelProperty("原料数量")
    @ExcelProperty(value = "原料数量", index = 8)
    private Double rawMaterialNumber;

    @ApiModelProperty("周转标签")
    @ExcelProperty(value = "周转标签", index = 9)
    private String turnoverLabel;

    @ApiModelProperty("周转数量")
    @ExcelProperty(value = "周转数量", index = 10)
    private Long turnoverQuantity;

    @ApiModelProperty("使用数量")
    @ExcelProperty(value = "使用数量", index = 11)
    private Long usedNumber;

    @ApiModelProperty("是否允许跨订单 0-否，1-是")
    @ExcelIgnore
    private String crossOrder;

    @ApiModelProperty("是否允许跨订单")
    @ExcelProperty(value = "是否允许跨订单", index = 12)
    private String crossOrderDesc;

    @ApiModelProperty(name = "piType" , value = "pi膜类别 A-正膜，B-反膜")
    @ExcelIgnore
    private String piType;

    @ApiModelProperty(name = "pi膜类别")
    @ExcelProperty(value = "pi膜类别", index = 13)
    private String piTypeDesc;

    @ApiModelProperty("班次")
    @ExcelProperty(value = "班次", index = 14)
    private String shift;

    @ApiModelProperty("创建时间")
    @ExcelProperty(value = "创建时间", index = 15)
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    @ExcelProperty(value = "创建人", index = 16)
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty("批次号")
    @ExcelIgnore
    private String batchNumber;

    @ApiModelProperty("日期")
    @ExcelIgnore
    private String datestr;
}
