package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.RegularHelper;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(description = "新增入参")
public class GaugeAddReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;


    @ApiModelProperty(value = "治具名称")
    @NotBlank(message = "治具名称不能为空")
    @NotNull(message = "治具名称不能为空")
    private String gaugeName;

    @ApiModelProperty(value = "序列号上限个数")
    @NotNull(message = "序列号上限不能为空")
    private Integer serialNumberUpperLimit;

    @ApiModelProperty(value = "冶具良率下限")
    @NotNull(message = "冶具良率下限不能为空")
    private Integer yieldFloor;


    @ApiModelProperty(value = "治具状态：1 正常 2 保养中 3 已达上限 4 待保养 5 待维修 6 维修中 7 报废")
    private Integer gaugeStatus;

    @ApiModelProperty(value = "保养周期")
    @NotNull(message = "保养周期不能为空")
    private Long maintainCycle;


    @ApiModelProperty(value = "单据状态:已审核、未审核")
    private Integer status;


    @ApiModelProperty(value = "使用次数")
    private Long useCount;


    @ApiModelProperty(value = "备注")
    private String remark;


    @ApiModelProperty(value = "治/模具类别")
    @NotBlank(message = "治/模具类别不能为空")
    @NotNull(message = "治/模具类别不能为空")
    private String category;


    @ApiModelProperty(value = "治具类别")
    @NotBlank(message = "治具类别不能为空")
    @NotNull(message = "治具类别不能为空")
    private String gaugeType;

    @ApiModelProperty(value = "寿命上限")
    @NotNull(message = "寿命上限不能为空")
    private Long lifeUpperLimit;

    @ApiModelProperty(value = "制作日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date creationDate;


    @Override
    public void checkInput() {
        super.checkInput();
        Assert.isTrue(RegularHelper.checkNotNegtiveInteger(maintainCycle.toString()), ReportResponseCode.MAINTAIN_CYCLE_ERROR);
        Assert.isTrue(RegularHelper.checkNotNegtiveInteger(lifeUpperLimit.toString()), ReportResponseCode.LIFE_LIMIT_ERROR);
        Assert.isTrue(lifeUpperLimit > maintainCycle, ReportResponseCode.LIFE_LIMIT_LESS_MAINTAIN_CYCLE);
    }

    @ApiModelProperty(value = "工序编码")
    private String procedureCode;

    @ApiModelProperty(value = "工序名称")
    private String procedureName;

    @ApiModelProperty(value = "机种编码")
    private String machineCode;

    @ApiModelProperty(value = "机种名称")
    private String machineName;

    @ApiModelProperty(value = "穴数")
    private Integer cavity;

    @ApiModelProperty(value = "保养预警阈值")
    private Integer maintenanceWarningThreshold;

    @ApiModelProperty(value = "图纸流水号")
    private String sheetCode;

    @ApiModelProperty(value = "治具图纸名称")
    private String gaugeSheetName;

    @ApiModelProperty(value = "治具图纸文件地址")
    private String gaugeSheetAddress;

    @ApiModelProperty(value = "量测数据文件名称")
    private String measurementDataName;

    @ApiModelProperty(value = "量测数据文件地址")
    private String measurementDataAddress;
}