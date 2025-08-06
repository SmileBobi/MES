package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel(value = "生产异常查询入参")
public class ProductionErrorCensusReq extends CommonRequest {

    @ApiModelProperty(value = "统计开始时间")
    @NotNull
    private LocalDateTime statisticsStartTime;

    @ApiModelProperty(value = "统计结束时间")
    @NotNull
    private LocalDateTime statisticsEndTime;

    @ApiModelProperty(value = "机种编码")
    @NotNull
    private String machineTypeId;

}
