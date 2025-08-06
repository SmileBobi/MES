package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "返回参数")
public class GaugeOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "单据编码", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "序列号上限个数")
    @ExcelProperty(value = "序列号上限个数", index = 9)
    private Integer serialNumberUpperLimit;

    @ApiModelProperty(value = "冶具良率下限")
    @ExcelProperty(value = "冶具良率下限(%)", index = 10)
    private Integer yieldFloor;

    @ApiModelProperty(value = "治具状态：1 正常 2 保养中")
    @ExcelIgnore
    private Integer gaugeStatus;

    @ApiModelProperty(value = "单据状态:已审核、未审核")
    @ExcelIgnore
    private Integer status;

    @ApiModelProperty(value = "使用次数")
    @ExcelProperty(value = "使用次数", index = 2)
    private Long useCount;

    @ApiModelProperty(value = "保养周期")
    @ExcelProperty(value = "保养周期", index = 11)
    private Long maintainCycle;

    @ApiModelProperty(value = "上次保养次数")
    @ExcelProperty(value = "上次保养次数", index = 12)
    private Long lastMaintainCount;

    @ApiModelProperty(value = "预估下次保养次数")
    @ExcelProperty(value = "预估下次保养次数", index = 13)
    private Long estimateMaintainCount;

    @ApiModelProperty(value = "距离下次保养还剩次数")
    @ExcelProperty(value = "距离下次保养还剩次数", index = 14)
    private Long surplusUseCount;

    @ApiModelProperty(value = "治具类别")
    @ExcelIgnore
    private String gaugeType;

    @ApiModelProperty(value = "治/模具类别")
    @ExcelIgnore
    private String category;

    @ApiModelProperty(value = "治具寿命上限")
    @ExcelProperty(value = "治具寿命上限", index = 16)
    private Long lifeUpperLimit;

    @ApiModelProperty(value = "制造日期")
    @ExcelProperty(value = "制造日期", index = 17)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date creationDate;

    @ApiModelProperty(value = "备注")
    @ExcelIgnore
    private String remark;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 7)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelProperty(value = "更新时间", index = 8)
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelIgnore
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "创建人名称")
    @ExcelProperty(value = "创建人", index = 5)
    private String createUserName;

    @ApiModelProperty(value = "更新人名称")
    @ExcelProperty(value = "更新人", index = 6)
    private String updateUserName;

    @ApiModelProperty(value = "单据状态详情")
    @ExcelProperty(value = "单据状态", index = 3)
    private String statusDesc;

    @ApiModelProperty(value = "治具状态详情")
    @ExcelProperty(value = "治具状态", index = 4)
    private String gaugeStatusDesc;

    @ApiModelProperty(value = "治具类别")
    @ExcelProperty(value = "治具类别", index = 15)
    private String gaugeTypeDesc;

    @ApiModelProperty(value = "治/模具类别")
    @ExcelProperty(value = "治/模具类别", index = 18)
    private String categoryDesc;

    @ApiModelProperty(value = "工序编码")
    @ExcelIgnore
    private String procedureCode;

    @ApiModelProperty(value = "工序名称")
    @ExcelIgnore
    private String procedureName;

    @ApiModelProperty(value = "机种编码")
    @ExcelIgnore
    private String machineCode;

    @ApiModelProperty(value = "机种名称")
    @ExcelIgnore
    private String machineName;

    @ApiModelProperty(value = "穴数")
    @ExcelIgnore
    private Integer cavity;

    @ApiModelProperty(value = "保养预警阈值")
    @ExcelIgnore
    private Integer maintenanceWarningThreshold;

    @ApiModelProperty(value = "上传图纸流水号")
    @ExcelIgnore
    private String sheetCode;

    @ApiModelProperty(value = "上传图纸名称")
    @ExcelIgnore
    private String gaugeSheetName;

    @ApiModelProperty(value = "上传图纸地址")
    @ExcelIgnore
    private String gaugeSheetAddress;

    @ApiModelProperty(value = "上传量测数据名称")
    @ExcelIgnore
    private String measurementDataName;

    @ApiModelProperty(value = "上传量测数据地址")
    @ExcelIgnore
    private String measurementDataAddress;

    @ApiModelProperty(value = "验收时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    @ExcelIgnore
    private Date acceptTime;

    @ApiModelProperty(value = "验收人")
    @ExcelIgnore
    private String acceptName;

    @ApiModelProperty(value = "验收人名称")
    @ExcelIgnore
    private String acceptUserName;

    @ExcelIgnore
    @ApiModelProperty(value = "最新使用时间")
    private Date lastUseDate;

}