package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "CCD统计出参")
public class ReportCensusOutput{

    @ApiModelProperty(value = "总数")
    private Integer total;

    @ApiModelProperty(value = "OK数")
    private Integer okNum;

    @ApiModelProperty(value = "NG数")
    private Integer ngNum;
}