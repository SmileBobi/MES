package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "治具维修确认入参")
public class GaugeMaintenanceConfirmReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "维修结果【1-OK;0-NG】")
    @NotBlank(message = "维修结果不能为空")
    @NotNull(message = "维修结果不能为空")
    private String result;

    @ApiModelProperty(value = "治具相关文件详细")
    private GaugeFileDetailsEntity fileDetailsEntity;

}