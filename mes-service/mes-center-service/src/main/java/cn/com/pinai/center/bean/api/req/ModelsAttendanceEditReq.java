package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.enums.ShiftTypeEnum;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(description = "机种每日出勤表")
public class ModelsAttendanceEditReq extends CommonRequest {

    @ApiModelProperty(value = "考勤编码", required = true)
    private String attendanceId;


    @ApiModelProperty(value = "考勤日期", required = true)
    @NotNull(message = "考勤日期不能为空")
    private LocalDate attendanceDate;

    @ApiModelProperty(value = "机种编码", required = true)
    @NotBlank(message = "机种不能为空")
    private String machineTypeId;

    @ApiModelProperty(value = "班次【A、B】", required = true)
    @NotBlank(message = "班次不能为空")
    private String shift;

    @ApiModelProperty(value = "应到人数", required = true)
    @NotNull(message = "应到人数不能为空")
    @Min(value = 0, message = "应到人数不能小于0")
    private Integer supposedNum;

    @ApiModelProperty(value = "实到人数", required = true)
    @NotNull(message = "实到人数不能为空")
    @Min(value = 0, message = "实到人数不能为空")
    private Integer actualNum;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.isTrue(actualNum > supposedNum, "实到人数不应大于应到人数");
        ParamHelper.nonNull(ShiftTypeEnum.getDescrByCode(this.shift), "未知类型班次");
    }

}