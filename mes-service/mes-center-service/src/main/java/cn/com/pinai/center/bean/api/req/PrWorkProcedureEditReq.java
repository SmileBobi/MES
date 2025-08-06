package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "工艺路线工序编辑入参")
public class
PrWorkProcedureEditReq extends CommonRequest {

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "序号")
    private Integer serialNum;

    @ApiModelProperty(value = "报工：true：需报工 false：不需报工")
    private Boolean workReport;

    private String workReportNonScan;

    @ApiModelProperty(value = "设备")
    private List<String> equipmentList;
}