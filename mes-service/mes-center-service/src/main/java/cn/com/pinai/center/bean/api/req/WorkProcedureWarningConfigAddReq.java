package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("新增预警配置信息")
public class WorkProcedureWarningConfigAddReq {

    @ApiModelProperty(value = "预警时间间隔")
    private Integer warningTimeInterval;

    @ApiModelProperty(value = "预警数量下限")
    private Integer warningLowLimit;
    
}
