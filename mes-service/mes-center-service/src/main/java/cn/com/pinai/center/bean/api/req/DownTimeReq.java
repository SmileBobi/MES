package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.enums.ManageKanbanTimeTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author zhxk
 */
@Data
@ApiModel(value = "设备宕机统计")
public class DownTimeReq extends CommonRequest {

    @ApiModelProperty(value = "机种Id")
    private String machineTypeId;

    @ApiModelProperty(value = "设备Id")
    private String equipmentId;

    @ApiModelProperty("时间查询类型 昨日-yesterday,本周-week,本月-month,本年-year,日历时间-calendar")
    private String timeQueryType;

    @ApiModelProperty(value = "日历时间区间开始时间")
    private LocalDateTime startTime;

    @ApiModelProperty(value = "日历时间区间结束时间")
    private LocalDateTime endTime;

    @JsonIgnore
    @ApiModelProperty(value = "设备Ids")
    private List<String> equipmentIds;

    @Override
    public void checkInput() {
        ManageKanbanTimeTypeEnum enumByCode = ManageKanbanTimeTypeEnum.getEnumByType(this.timeQueryType);
        Assert.notNull(enumByCode, ReportResponseCode.MANAGE_KANBAN_TIME_TYPE_ERROR, this.timeQueryType);
    }
}
