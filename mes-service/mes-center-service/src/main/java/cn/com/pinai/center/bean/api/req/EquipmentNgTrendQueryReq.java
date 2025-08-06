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
@ApiModel(value = "设备不良趋势")
public class EquipmentNgTrendQueryReq extends CommonRequest {

    @ApiModelProperty(value = "设备编码")
    @NotNull
    private List<String> equipmentNgTrend;

    @ApiModelProperty(value = "统计开始时间")
    @NotNull
    private LocalDateTime statisticsStartTime;

    @ApiModelProperty(value = "看板机种")
    @NotBlank
    @NotNull
    private String machineTypeId;
}
