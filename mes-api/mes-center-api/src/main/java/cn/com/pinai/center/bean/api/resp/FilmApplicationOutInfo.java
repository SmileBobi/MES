package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "贴膜记录信息")
public class FilmApplicationOutInfo extends CommonOutput {

    @ExcelIgnore
    private Long id;

    @ApiModelProperty("订单编号")
    @ExcelProperty(value = "订单编号", index = 0)
    private String orderId;

    @ApiModelProperty("物料编码")
    @ExcelProperty(value = "物料编码", index = 1)
    private String materialCode;

    @ApiModelProperty("设备编号")
    @ExcelProperty(value = "设备编号", index = 2)
    private String equipmentId;

    @ApiModelProperty("产线")
    @ExcelProperty(value = "产线", index = 3)
    private String productionLine;

    @ApiModelProperty("治具编码")
    @ExcelProperty(value = "治具编码", index = 4)
    private String gaugeCode;

    @ApiModelProperty("班次")
    @ExcelProperty(value = "班次", index = 5)
    private String classes;

    @ApiModelProperty("Cu标签")
    @ExcelProperty(value = "Cu标签", index = 6)
    private String cuLabel;

    @ApiModelProperty("PI正膜标签")
    @ExcelProperty(value = "PI正膜标签", index = 7)
    private String piPositiveLabel;

    @ApiModelProperty("PI反膜标签")
    @ExcelProperty(value = "PI反膜标签", index = 8)
    private String piNegativeLabel;

    @ApiModelProperty("周转标签")
    @ExcelProperty(value = "周转标签", index = 9)
    private String turnoverLabel;

    @ApiModelProperty("周转数量")
    @ExcelProperty(value = "周转数量", index = 10)
    private Integer turnoverQuantity;

    @ApiModelProperty("使用数量")
    @ExcelProperty(value = "使用数量", index = 11)
    private Integer useCount;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 12)
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    @ExcelProperty(value = "创建人", index = 13)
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
