package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@ApiModel(description = "物料清单表编辑入参")
public class MaterialBillEditReq extends CommonRequest {


    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "单位")
    private String company;

    @ApiModelProperty(value = "用量")
    private BigDecimal dosage;
}