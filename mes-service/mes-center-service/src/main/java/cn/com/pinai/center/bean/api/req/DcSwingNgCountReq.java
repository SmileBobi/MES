package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("DC摆放数量/NG数量请求参数")
public class DcSwingNgCountReq {

    @ApiModelProperty(value = "二维码")
    @NotBlank(message = "qrCode：二维码不能为空")
    private String qrCode;

    @ApiModelProperty(value = "类别 OK-摆放数量  NG-ng数量")
    @NotBlank(message = "type：类别不能为空")
    private String type;
}
