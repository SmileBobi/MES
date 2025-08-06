package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProcessNgYieldQueryReq extends CommonRequest {

    @ApiModelProperty(value = "统计工序")
    @NotNull
    private List<String> produceNgYield;

    @ApiModelProperty(value = "统计开始时间")
    @NotNull
    private LocalDateTime statisticsStartTime;

    @ApiModelProperty(value = "统计结束时间")
    @NotNull
    private LocalDateTime statisticsEndTime;

    @ApiModelProperty(value = "机种编号")
    @NotBlank
    private String machineTypeId;
}
