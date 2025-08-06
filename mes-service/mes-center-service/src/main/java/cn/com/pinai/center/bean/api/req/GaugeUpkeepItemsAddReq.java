package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "新增入参")
public class GaugeUpkeepItemsAddReq extends CommonRequest {

    @ApiModelProperty(value = "保养项内容")
    @NotBlank(message = "保养项不能为空")
    @NotNull(message = "保养项不能为空")
    private String content;

    @ApiModelProperty(value = "SOP文件地址")
    private String fileAddress;

}