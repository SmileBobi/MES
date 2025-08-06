package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "序列号编码规新增入参")
public class SerialNumberRuleAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码")
    @NotBlank(message = "物料编码不能为空")
    @NotNull(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "编码规则")
    @NotBlank(message = "编码规则不能为空")
    @NotNull(message = "编码规则不能为空")
    private String rule;

    @ApiModelProperty(value = "索引")
    @NotNull(message = "索引不能为空")
    private Integer codeIndex;

    @ApiModelProperty(value = "条码位数")
    @NotNull(message = "条码位数不能为空")
    private Integer digit;


    @ApiModelProperty(value = "机种代码")
    private String machineTypeCode;

    @ApiModelProperty(value = "BusBar厂商代码")
    private String busBarCode;

    @ApiModelProperty(value = "Flex厂商代码")
    private String flexCode;

    @ApiModelProperty(value = "Tco厂商代码")
    private String tcoCode;

    @ApiModelProperty(value = "Rev信息")
    private String revInformation;

    @ApiModelProperty(value = "生产日期(类型有YYMMDD、YYWWDD、YMMDD、YWWD)")
    private String productTime;

    @ApiModelProperty(value = "生产线体班别")
    private String lineClass;

    @ApiModelProperty(value = "流水号位数")
    private Integer serialNumberDigit;

    @ApiModelProperty(value = "编码顺序/种类")
    @NotBlank(message = "编码顺序不能为空")
    private String encodingType;
}