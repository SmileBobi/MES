package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("TCO投料")
public class FactoryCustomLabelCompareUpdateReq {

    @ApiModelProperty(value = "厂内批次编码")
    @NotBlank(message = "厂内批次编码不能为空")
    private String batchCode;

    @ApiModelProperty(value = "客户批次编码")
    @NotBlank(message = "客户批次编码不能为空")
    private String customCode;

}
