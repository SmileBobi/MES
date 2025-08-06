package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "返回参数")
public class CCDPointDataOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "序列号")
    private String orderId;

    @ApiModelProperty(value = "序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "点位")
    private Integer pointId;

    @ApiModelProperty(value = "替换前图片地址")
    private String replaceBeforeUrl;

    @ApiModelProperty(value = "替换后图片地址")
    private String replaceAfterUrl;

    @ApiModelProperty(value = "图片判断结果")
    private Integer result;
}