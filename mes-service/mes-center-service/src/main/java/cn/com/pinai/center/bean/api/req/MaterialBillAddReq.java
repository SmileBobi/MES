package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@ApiModel(description = "物料清单表新增入参")
public class MaterialBillAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码")
    @NotBlank(message = "物料编码不能为空")
    @NotNull(message = "物料编码不能为空")
    private String materialCode;


    @ApiModelProperty(value = "TCO物料编码")
    @NotBlank(message = "TCO物料编码不能为空")
    @NotNull(message = "TCO物料编码不能为空")
    private String tcoMaterialCode;

    @ApiModelProperty(value = "单位")
    @NotBlank(message = "单位不能为空")
    @NotNull(message = "单位不能为空")
    private String company;


    @ApiModelProperty(value = "用量")
    @NotNull(message = "用量不能为空")
    private BigDecimal dosage;
}