package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "预警统计信息")
public class WorkProcedureWarningStatisticsOutInfo extends CommonOutput {
    /**
     * id自增
     */
    @ApiModelProperty("id自增")
    private Long id;

    /**
     * 工序编码
     */
    @ApiModelProperty("工序编码")
    private String code;

    /**
     * 工序名称
     */
    @ApiModelProperty("工序名称")
    private String name;

    /**
     * 机种编码
     */
    @ApiModelProperty("机种编码")
    private String machineCode;

    /**
     * 机种名称
     */
    @ApiModelProperty("机种名称")
    private String machineName;

    /**
     * 良率预警值下限
     */
    @ApiModelProperty("良率预警值下限")
    private Double lowLimit;

    /**
     * 良率值
     */
    @ApiModelProperty("良率值")
    private Double warningValue;

    /**
     * 良品数
     */
    @ApiModelProperty("良品数")
    private Integer okNumber;

    /**
     * 不良数
     */
    @ApiModelProperty("不良数")
    private Integer ngNumber;

    /**
     * 是否预警
     */
    @ApiModelProperty("是否预警")
    private Integer isWarning;

    /**
     * 取值时间段
     */
    @ApiModelProperty("取值时间段")
    private String valuePeriod;
}
