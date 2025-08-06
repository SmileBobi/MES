package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "贴膜信息校验参数")
public class FilmApplicationCheckReq extends CommonRequest {

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "订单编号不能为空")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "Cu周转标签")
    private String cuLabel;

    @ApiModelProperty(value = "PI正膜标签")
    private String piPositiveLabel;

    @ApiModelProperty(value = "PI反膜标签")
    private String piNegativeLabel;

    @ApiModelProperty(value = "PI膜类别((A:正膜B:反膜)")
    private String piType;

}
