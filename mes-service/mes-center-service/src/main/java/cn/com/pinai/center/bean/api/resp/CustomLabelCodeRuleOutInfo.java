package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
@ApiModel(value = "客户信息")
public class CustomLabelCodeRuleOutInfo extends CommonOutput {

    @ApiModelProperty(value = "客户料号")
    private String customCode;


    @ApiModelProperty(value = "间隔符")
    private String intervalSymbol;


    @ApiModelProperty(value = "客户料号位置")
    private String customCodePosition;


    @ApiModelProperty(value = "客户料号是否需截取")
    private String customCodeIsNeedSubstr;


    @ApiModelProperty(value = "客户料号截取位置（起始字符，截取位数）")
    private String customCodeSubstrPosition;


    @ApiModelProperty(value = "数量位置")
    private String countPosition;


    @ApiModelProperty(value = "数量是否需要截取")
    private String countIsNeedSubstr;


    @ApiModelProperty(value = "数量截取位置（起始字符，截取位数）")
    private String countSubstrPosition;


}
