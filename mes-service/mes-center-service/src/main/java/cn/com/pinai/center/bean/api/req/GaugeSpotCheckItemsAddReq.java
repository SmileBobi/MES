package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "新增入参")
public class GaugeSpotCheckItemsAddReq extends CommonRequest {

    @ApiModelProperty(value = "点检类别 1-日点检  2-月点检")
    private Integer spotCheckType;

    @ApiModelProperty(value = "保养项内容")
    @NotBlank(message = "保养项不能为空")
    @NotNull(message = "保养项不能为空")
    private String content;

}