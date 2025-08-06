package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(description = "客户标签编码规则新增入参")
public class CustomLabelCodeRuleAddReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Long id;


    @ApiModelProperty(value = "客户料号")
    @NotBlank(message = "客户料号不能为空")
    private String customCode;


    @ApiModelProperty(value = "间隔符")
    @NotBlank(message = "间隔符不能为空")
    private String intervalSymbol;


    @ApiModelProperty(value = "客户料号位置")
    @NotBlank(message = "客户料号位置不能为空")
    private String customCodePosition;


    @ApiModelProperty(value = "客户料号是否需截取")
    @NotBlank(message = "客户料号是否需截取不能为空")
    private String customCodeIsNeedSubstr;


    @ApiModelProperty(value = "客户料号截取位置（起始字符，截取位数）")
    private String customCodeSubstrPosition;


    @ApiModelProperty(value = "数量位置")
    private String countPosition;


    @ApiModelProperty(value = "数量是否需要截取")
    private String countIsNeedSubstr;


    @ApiModelProperty(value = "数量截取位置（起始字符，截取位数）")
    private String countSubstrPosition;

    @Override
    public void checkInput() {
        super.checkInput();
        String regex = "^\\d+,\\d+$";
        if("1".equals(customCodeIsNeedSubstr)){
            Assert.isTrue(!ObjectUtil.isNull(customCodeSubstrPosition), ReportResponseCode.CUSTOM_CODE_SUBSTR_POSITION_CANNOT_NULL);
        }
        if("1".equals(countIsNeedSubstr)){
            Assert.isTrue(!ObjectUtil.isNull(countSubstrPosition), ReportResponseCode.COUNT_SUBSTR_POSITION_CANNOT_NULL);
        }
        if(!ObjectUtil.isNull(customCodeSubstrPosition)){
            Assert.isTrue(customCodeSubstrPosition.matches(regex), ReportResponseCode.CUSTOM_CODE_SUBSTR_POSITION_ERROR);
        }
        if(!ObjectUtil.isNull(countSubstrPosition)){
            Assert.isTrue(countSubstrPosition.matches(regex), ReportResponseCode.CUSTOM_CODE_SUBSTR_POSITION_ERROR);
        }
    }


}