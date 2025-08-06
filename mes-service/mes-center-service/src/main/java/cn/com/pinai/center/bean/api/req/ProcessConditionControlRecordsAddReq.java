package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.api.entity.ProcessConditionControlCheckDataEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "制程条件管制新增入参")
public class ProcessConditionControlRecordsAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "工序code(管制内容code)")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称（管制内容）")
    private String workProcedureName;

    @ApiModelProperty(value = "站别")
    private String stationType;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private Integer finalResult;

    @ApiModelProperty(value = "校验数据")
    private List<ProcessConditionControlCheckDataEntity> CheckDataEntities;

}