package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * pda出货标签追溯输出信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class ShippingLabelOutInfo extends CommonOutput {

    @ApiModelProperty(value = "客户id")
    @ExcelProperty(value = "客户", index = 0)
    private String customId;

    @ApiModelProperty(value = "厂内料号")
    @ExcelProperty(value = "厂内料号", index = 1)
    private String materialCode;

    @ApiModelProperty(value = "厂内标签编码")
    @ExcelProperty(value = "厂内标签编码", index = 2)
    private String factoryCode;

    @ApiModelProperty(value = "客户标签编码")
    @ExcelProperty(value = "客户标签编码", index = 3)
    private String customCode;

    @ApiModelProperty(value = "客户料号")
    @ExcelProperty(value = "客户料号", index = 4)
    private String customMaterialCode;

    @ApiModelProperty(value = "客户批次号")
    @ExcelProperty(value = "客户批次号", index = 5)
    private String customBatchCode;

    @ApiModelProperty(value = "卷盘号")
    @ExcelProperty(value = "卷盘号", index = 6)
    private String reelCode;

    @ApiModelProperty(value = "发货数量")
    @ExcelProperty(value = "发货数量", index = 7)
    private Integer shipmentQuantity;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "扫描时间", index = 8)
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    @ExcelProperty(value = "扫描人", index = 9)
    private String createUser;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "类型")
    @ExcelIgnore
    private String type;

}
