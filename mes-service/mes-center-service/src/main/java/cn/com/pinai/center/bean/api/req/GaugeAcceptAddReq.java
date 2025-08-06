package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(description = "治具维修确认入参")
public class GaugeAcceptAddReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @NotBlank(message = "治具名称不能为空")
    @NotNull(message = "治具名称不能为空")
    private String gaugeName;

    @ApiModelProperty(value = "验收日期")
    private Date acceptTime;

    @ApiModelProperty(value = "治具相关文件详细")
    private GaugeFileDetailsEntity fileDetailsEntity;

}