package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel("统计CCD数据请求")
public class CensusDataReq {

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "统计开始时间")
    @NotNull(message = "统计开始时间不能为空")
    private Date startTime;

    @ApiModelProperty(value = "报工类型")
    @NotBlank(message = "报工类型不能为空")
    private String reportType;
}
