package cn.com.pinai.center.bean.api.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 尺寸查询请求
 */
@Data
@ApiModel(value = "尺寸查询请求")
public class QualitySizeReq {
    @ApiModelProperty(name = "materialCode" , value = "物料编码 / 料号")
    @NotBlank(message = "物料编码 / 料号不能为空")
    private String materialCode;

    @ApiModelProperty(name = "produce" , value = "制造站别/工序")
    @NotBlank(message = "制造站别/工序不能为空")
    private String produce;

    @ApiModelProperty(name = "standard" , value = "尺寸标准")
    private String standard;

    @ApiModelProperty(name = "beginTime" , value = "起始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @NotNull(message = "起始时间不能为空")
    private Date beginTime;

    @ApiModelProperty(name = "endTime" , value = "结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @NotNull(message = "结束时间不能为空")
    private Date endTime;

    @ApiModelProperty(name = "machineNumber" , value = "机器编号")
    private String machineNumber;
}
