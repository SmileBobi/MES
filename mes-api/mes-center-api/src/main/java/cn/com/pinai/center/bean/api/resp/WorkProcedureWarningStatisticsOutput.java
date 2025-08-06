package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "预警统计信息")
public class WorkProcedureWarningStatisticsOutput extends CommonOutput {
    /**
     * id自增
     */
    @ApiModelProperty("id自增")
    @ExcelIgnore
    private Long id;

    /**
     * 工序编码
     */
    @ApiModelProperty("工序编码")
    @ExcelIgnore
    private String code;

    /**
     * 工序名称
     */
    @ApiModelProperty("工序名称")
    @ExcelProperty(value = "工序名称", index = 0)
    private String name;

    /**
     * 机种编码
     */
    @ApiModelProperty("机种编码")
    @ExcelIgnore
    private String machineCode;

    /**
     * 机种名称
     */
    @ApiModelProperty("机种名称")
    @ExcelProperty(value = "机种名称", index = 1)
    private String machineName;

    /**
     * 良率预警值下限
     */
    @ApiModelProperty("良率预警值下限")
    @ExcelProperty(value = "良率预警值下限", index = 2)
    private Double lowLimit;

    /**
     * 良率值
     */
    @ApiModelProperty("良率值")
    @ExcelProperty(value = "良率值", index = 3)
    private Double warningValue;

    /**
     * 良品数
     */
    @ApiModelProperty("良品数")
    @ExcelProperty(value = "良品数", index = 4)
    private Integer okNumber;

    /**
     * 不良数
     */
    @ApiModelProperty("不良数")
    @ExcelProperty(value = "不良数", index = 5)
    private Integer ngNumber;

    /**
     * 是否预警
     */
    @ApiModelProperty("是否预警")
    @ExcelIgnore
    private Integer isWarning;


    /**
     * 是否预警
     */
    @ApiModelProperty("是否预警")
    @ExcelProperty(value = "是否预警", index = 6)
    private String warningFlag;

    /**
     * 取值时间段
     */
    @ApiModelProperty("取值时间段")
    @ExcelProperty(value = "取值时间段", index = 7)
    private String valuePeriod;
}
