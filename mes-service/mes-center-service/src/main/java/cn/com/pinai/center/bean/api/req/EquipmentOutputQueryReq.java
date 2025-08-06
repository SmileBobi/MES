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
@ApiModel(value = "设备产出查询入参")
public class EquipmentOutputQueryReq extends CommonRequest {

    @ApiModelProperty(value = "设备编码")
    @NotNull
    private List<String> equipmentOutput;

    @ApiModelProperty(value = "看板机种")
    @NotBlank
    @NotNull
    private String machineTypeId;

    @ApiModelProperty(value = "A班开始时间")
    @NotNull
    private LocalDateTime shiftAStartTime;

    @ApiModelProperty(value = "A班结束时间")
    @NotNull
    private LocalDateTime shiftAEndTime;

    @ApiModelProperty(value = "B班开始时间")
    @NotNull
    private LocalDateTime shiftBStartTime;

    @ApiModelProperty(value = "B班结束时间")
    @NotNull
    private LocalDateTime shiftBEndTime;

}
