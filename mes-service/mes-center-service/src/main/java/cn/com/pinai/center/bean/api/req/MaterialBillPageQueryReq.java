package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "物料清单表分页查询入参")
public class MaterialBillPageQueryReq extends PageQueryRequest {
    @ApiModelProperty(value = "物料编码")
    private String materialCode;


    @ApiModelProperty(value = "物料名称")
    private String materialName;


    @ApiModelProperty(value = "TCO物料编码")
    private String tcoMaterialCode;

    @ApiModelProperty(value = "TCO物料名称")
    private String tcoMaterialName;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer billState;

}