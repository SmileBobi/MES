package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "制程条件管制编辑入参")
public class ProcessConditionControlRecordsEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;


    @ApiModelProperty(value = "订单ID")
    private String orderId;


    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;


    @ApiModelProperty(value = "工序名称（管制内容）")
    private String workProcedureName;


    @ApiModelProperty(value = "站别")
    private String stationType;


    @ApiModelProperty(value = "校验员")
    private String verifier;


    @ApiModelProperty(value = "规格值（mm）")
    private BigDecimal specificationValue;


    @ApiModelProperty(value = "公差（mm）")
    private BigDecimal tolerance;


    @ApiModelProperty(value = "实测数值")
    private String testData;


    @ApiModelProperty(value = "规格说明")
    private String description;


    @ApiModelProperty(value = "判定结果【1-OK;0-NG】")
    private Integer result;


    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private Integer finalResult;


}