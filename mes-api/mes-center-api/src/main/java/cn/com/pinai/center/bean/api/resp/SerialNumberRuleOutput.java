package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "序列号编码规则表返回参数")
public class SerialNumberRuleOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "物料编码")
    @ExcelProperty(value = "物料编码", index = 0)
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    @ExcelProperty(value = "物料名称", index = 1)
    private String materialName;

    @ApiModelProperty(value = "编码规则")
    @ExcelProperty(value = "编码规则", index = 2)
    private String rule;

    @ApiModelProperty(value = "索引")
    @ExcelProperty(value = "索引", index = 3)
    private Integer codeIndex;

    @ApiModelProperty(value = "条码位数")
    @ExcelProperty(value = "条码位数", index = 4)
    private Integer digit;

    @ApiModelProperty(value = "机种代码")
    @ExcelProperty(value = "机种代码", index = 5)
    private String machineTypeCode;

    @ApiModelProperty(value = "BusBar厂商代码")
    @ExcelProperty(value = "BusBar厂商代码", index = 6)
    private String busBarCode;

    @ApiModelProperty(value = "Flex厂商代码")
    @ExcelProperty(value = "Flex厂商代码", index = 7)
    private String flexCode;

    @ApiModelProperty(value = "Tco厂商代码")
    @ExcelProperty(value = "Tco厂商代码", index = 8)
    private String tcoCode;

    @ApiModelProperty(value = "Rev信息")
    @ExcelProperty(value = "Rev信息", index = 9)
    private String revInformation;

    @ApiModelProperty(value = "生产日期")
    @ExcelProperty(value = "生产日期", index = 10)
    private String productTime;

    @ApiModelProperty(value = "生产线体班别")
    @ExcelProperty(value = "生产线体班别", index = 11)
    private String lineClass;

    @ApiModelProperty(value = "流水号位数")
    @ExcelProperty(value = "流水号位数", index = 12)
    private Integer serialNumberDigit;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 13)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelProperty(value = "更新时间", index = 14)
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelProperty(value = "创建人", index = 15)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelProperty(value = "更新人", index = 16)
    private String updateUser;

    @ApiModelProperty(value = "编码顺序/种类")
    @ExcelIgnore
    private String encodingType;

    @ApiModelProperty(value = "编码顺序/种类")
    @ExcelProperty(value = "编码顺序", index = 17)
    private String encodingTypeDesc;

}