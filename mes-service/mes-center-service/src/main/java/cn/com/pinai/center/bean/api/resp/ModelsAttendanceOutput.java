package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(description = "机种每日出勤表")
public class ModelsAttendanceOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "考勤编码")
    private String attendanceId;

    @ApiModelProperty(value = "考勤日期")
    private LocalDate attendanceDate;

    @ApiModelProperty(value = "机种编码")
    private String machineTypeId;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "班次【A、B】")
    private String shift;

    @ApiModelProperty(value = "应到人数")
    private Integer supposedNum;

    @ApiModelProperty(value = "实到人数")
    private Integer actualNum;

    @ApiModelProperty(value = "状态【1-已审核；2-未审核】")
    private Integer status;

    @ApiModelProperty(value = "审核人")
    private String auditor;

    @ApiModelProperty(value = "审核时间")
    private LocalDateTime auditTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "创建人名称")
    private String createUserNickname;

    @ApiModelProperty(value = "审批人名称")
    private String auditorNickname;

    @ApiModelProperty(value = "修改人名称")
    private String updateUserNickname;

}