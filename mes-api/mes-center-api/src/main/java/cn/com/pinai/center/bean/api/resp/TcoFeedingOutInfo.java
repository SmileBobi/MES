package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * TCO投料输出信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class TcoFeedingOutInfo extends CommonOutput {

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编码", index = 0)
    private String orderId;

    @ApiModelProperty(value = "订单数量")
    @ExcelProperty(value = "订单数量", index = 1)
    private Integer orderQuantity;

    @ApiModelProperty(value = "原材料批次号")
    @ExcelProperty(value = "原材料批次号", index = 7)
    private String materialCode;

    @ApiModelProperty(value = "投料时间")
    @ExcelProperty(value = "投料时间", index = 8)
    private Date createTime;

    @ApiModelProperty(value = "投料人名称")
    @ExcelProperty(value = "投料人名称", index = 9)
    private String createUser;

    @ApiModelProperty(value = "领料数")
    @ExcelProperty(value = "领料数", index = 10)
    private Integer count;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty("添加时间")
    @ExcelIgnore
    private Date addTime;

    @ApiModelProperty(value = "成品料号")
    @ExcelProperty(value = "成品料号", index = 4)
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    @ExcelProperty(value = "TCO料号", index = 5)
    private String shipmentItemNo;

    @ApiModelProperty(value = "型号")
    @ExcelProperty(value = "型号", index = 6)
    private String model;

    @ApiModelProperty(value = "产线")
    @ExcelProperty(value = "产线", index = 3)
    private String productionLine;

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "班次")
    @ExcelProperty(value = "班次", index = 2)
    private String classes;

    @ApiModelProperty(value = "确认状态")
    @ExcelIgnore
    private Integer confirmStatus;

    @ApiModelProperty(value = "确认时间")
    @ExcelIgnore
    private Date confirmTime;

    @ApiModelProperty(value = "确认人")
    @ExcelIgnore
    private String confirmUser;

    @ApiModelProperty(value = "铜片类别")
    @ExcelIgnore
    private String copperPlateModel;

    @ApiModelProperty(value = "已打印数量")
    @ExcelIgnore
    private Integer printedQuantity;

    @ApiModelProperty(value = "已消耗数量")
    @ExcelIgnore
    private Integer deductionOfRemainingQuantity;

    @ApiModelProperty(value = "剩余可打印数量")
    @ExcelIgnore
    private Integer residuePrintQuantity = getResiduePrintQuantity();

    @ApiModelProperty(value = "产线编号")
    @ExcelIgnore
    private String productionLineId;

    @ApiModelProperty(value = "摆TCO数")
    @ExcelIgnore
    private Integer swingTco;

    @ApiModelProperty(value = "手动摆TCO数")
    @ExcelIgnore
    private Integer handSwingTco;

    @ApiModelProperty(value = "NG数量")
    @ExcelIgnore
    private Integer ngCount;


    public Integer getResiduePrintQuantity() {
        if (ObjectUtil.isNotEmpty(this.count) && ObjectUtil.isNotEmpty(this.printedQuantity)) {
            return this.count - this.printedQuantity;
        }
        return 0;
    }

}
