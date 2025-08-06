package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("传输CCD点位图片数据请求")
public class CCDPointDataReq extends CommonRequest {

    @ApiModelProperty(value = "序列号")
    @NotBlank(message = "序列号不能为空")
    @NotNull
    private String materialProductionCode;

    @ApiModelProperty(value = "点位")
    @NotNull(message = "点位不能为空")
    private Integer pointId;

    @ApiModelProperty(value = "图片地址")
    @NotBlank(message = "图片地址不能为空")
    @NotNull
    private String replaceAfterUrl;

    @ApiModelProperty(value = "图片判断结果")
    @NotNull(message = "图片判断结果不能为空(1-OK,0-NG)")
    private Integer result;
}