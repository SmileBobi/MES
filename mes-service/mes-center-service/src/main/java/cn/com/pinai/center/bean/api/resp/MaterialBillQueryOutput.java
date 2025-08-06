package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "物料清单表返回参数")
public class MaterialBillQueryOutput {

    @ApiModelProperty(value = "TCO物料编码")
    private String tcoMaterialCode;

    @ApiModelProperty(value = "TCO物料名称")
    private String tcoMaterialName;
}