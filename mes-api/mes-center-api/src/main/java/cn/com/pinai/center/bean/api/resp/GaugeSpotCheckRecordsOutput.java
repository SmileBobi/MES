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
public class GaugeSpotCheckRecordsOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "单据编码", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "点检类别 1-日点检  2-月点检")
    @ExcelProperty(value = "点检类别", index = 2)
    private Integer spotCheckType;

    @ApiModelProperty(value = "点检结果 1-OK  0-NG")
    @ExcelProperty(value = "点检结果", index = 3)
    private Integer spotCheckResult;

    @ApiModelProperty(value = "工序code")
    @ExcelProperty(value = "工序code", index = 4)
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    @ExcelProperty(value = "工序名称", index = 5)
    private String workProcedureName;

    @ApiModelProperty(value = "机种编码")
    @ExcelProperty(value = "机种编码", index = 6)
    private String machineTypeId;

    @ApiModelProperty(value = "机种名称")
    @ExcelProperty(value = "机种名称", index = 7)
    private String machineTypeName;

    @ApiModelProperty(value = "异常原因")
    @ExcelProperty(value = "异常原因", index = 8)
    private String reason;

    @ApiModelProperty(value = "点检人")
    @ExcelProperty(value = "点检人", index = 9)
    private String createUserName;

    @ApiModelProperty(value = "点检时间")
    @ExcelProperty(value = "点检时间", index = 9)
    private Date createTime;

}