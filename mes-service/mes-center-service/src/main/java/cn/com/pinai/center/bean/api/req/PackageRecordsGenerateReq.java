package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class PackageRecordsGenerateReq {


    @ApiModelProperty(value = "物料编号")
    @NotNull(message = "物料编号不能为空")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;


    @ApiModelProperty(value = "满箱数")
    @NotNull(message = "满箱数不能为空")
    private Integer packageCapacity;

    @ApiModelProperty(value = "包装日期")
    @NotNull(message = "包装日期不能为空")
    private LocalDate packageDate;
}
