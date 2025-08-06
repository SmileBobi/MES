package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "制程条件管制新增入参")
public class ProcessConditionControlAddReq extends CommonRequest {




    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;


    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;


    @ApiModelProperty(value = "工序名称（管制内容）")
    private String workProcedureName;


    @ApiModelProperty(value = "规格值（mm）")
    private BigDecimal specificationValue;


    @ApiModelProperty(value = "公差（mm）")
    private BigDecimal tolerance;


    @ApiModelProperty(value = "规格说明")
    private String description;


}