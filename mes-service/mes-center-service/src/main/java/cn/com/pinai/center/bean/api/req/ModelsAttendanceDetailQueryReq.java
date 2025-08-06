package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Date;

@Data
@ApiModel(description = "机种每日出勤详情查询")
public class ModelsAttendanceDetailQueryReq extends CommonRequest {

    @ApiModelProperty(value = "机种编码", required = true)
    @NotBlank(message = "机种不能为空")
    private String machineTypeId;

    @ApiModelProperty(value = "班次【A、B】", required = true)
    @NotBlank(message = "班次不能为空")
    private String shift;

    @ApiModelProperty(value = "考勤日期", required = true)
    @NotNull(message = "考勤日期不能为空")
    private LocalDate attendanceDate;

}
