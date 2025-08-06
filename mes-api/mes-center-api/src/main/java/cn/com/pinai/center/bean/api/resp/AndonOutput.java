package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "返回参数")
public class AndonOutput extends CommonOutput {
    @ApiModelProperty(value = "")
    @ExcelIgnore
    private String id;
    @ApiModelProperty(value = "安灯编号")
    @ExcelProperty(value = "安灯编号", index = 0)
    private String andonNo;
    @ApiModelProperty(value = "状态")
    @ExcelProperty(value = "状态", index = 1)
    private String status;
    @ApiModelProperty(value = "设备编号")
    @ExcelProperty(value = "设备编号", index = 2)
    private String deviceId;
    @ApiModelProperty(value = "告警时间")
    @ExcelProperty(value = "告警时间", index = 3)
    private Date alarmTime;
    @ApiModelProperty(value = "签到时间")
    @ExcelProperty(value = "签到时间", index = 4)
    private Date signInTime;
    @ApiModelProperty(value = "签到人")
    @ExcelProperty(value = "签到人", index = 5)
    private String signInPersonalNo;
    @ApiModelProperty(value = "解除时间")
    @ExcelProperty(value = "解除时间", index = 6)
    private Date removeTime;
    @ApiModelProperty(value = "解除人")
    @ExcelProperty(value = "解除人", index = 7)
    private String removePersonalNo;
    @ApiModelProperty(value = "签到时长")
    @ExcelProperty(value = "签到时长", index = 8)
    private String signInDuration;
    @ApiModelProperty(value = "解除时长")
    @ExcelProperty(value = "解除时长", index = 9)
    private String dealDuration;
    @ApiModelProperty(value = "机种")
    @ExcelProperty(value = "机种", index = 10)
    private String machineType;
    @ApiModelProperty(value = "产线")
    @ExcelProperty(value = "产线", index = 11)
    private String productLine;
    @ApiModelProperty(value = "签到人名")
    @ExcelProperty(value = "签到人名", index = 12)
    private String signInPersonalName;
    @ApiModelProperty(value = "解除人名")
    @ExcelProperty(value = "解除人名", index = 13)
    private String removePersonalName;
    @ApiModelProperty(value = "告警信息")
    @ExcelProperty(value = "告警信息", index = 14)
    List<AlarmOutput> alarmResList;
}