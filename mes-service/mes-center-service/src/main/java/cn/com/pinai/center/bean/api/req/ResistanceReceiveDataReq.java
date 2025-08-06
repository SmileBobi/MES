package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

@Data
@ApiModel("传输电阻数据请求")
public class ResistanceReceiveDataReq {

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    @NotNull
    private String equipment;

    @ApiModelProperty(value = "序列号")
    @NotBlank(message = "序列号不能为空")
    @NotNull
    private String sequence;

    @ApiModelProperty(value = "结果")
    @NotNull(message = "结果不能为空")
    private Integer result;

    @ApiModelProperty(value = "报工时间")
    @NotBlank(message = "报工时间不能为空")
    @NotNull
    private Date operationTime;

    @ApiModelProperty(value = "操作人员")
    @NotBlank(message = "操作人员不能为空")
    @NotNull
    private String operationUser;

    @ApiModelProperty(value = "电阻列表")
    @NotNull(message = "电阻不能为空")
    private List<ResistanceDataEntity> resistanceList;
}
