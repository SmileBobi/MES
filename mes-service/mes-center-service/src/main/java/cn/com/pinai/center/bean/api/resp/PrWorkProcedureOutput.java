package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "工艺路线工序出参")
public class PrWorkProcedureOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Long id;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "工艺路线编号")
    private String processCode;

    @ApiModelProperty(value = "序号")
    private Integer serialNum;

    @ApiModelProperty(value = "报工：0：需报工 1：不需报工")
    private Boolean workReport;

    private String workReportNonScan;

    @ApiModelProperty(value = "设备List")
    private List<String> equipmentList;
}