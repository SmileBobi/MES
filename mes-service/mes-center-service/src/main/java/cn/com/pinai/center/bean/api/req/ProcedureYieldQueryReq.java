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
@ApiModel(value = "工序产量查询入参")
public class ProcedureYieldQueryReq extends CommonRequest {

    @ApiModelProperty(value = "机种编码")
    @NotNull
    @NotBlank
    private String machineTypeId;

    @ApiModelProperty(value = "工序编码")
    @NotNull
    @NotBlank
    private List<String> produceOutputTrend;

    @ApiModelProperty(value = "统计开始时间")
    @NotNull
    private LocalDateTime statisticsStartTime;
}
