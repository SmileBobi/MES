package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "工艺路线工序查询入参")
public class PrWorkProcedureQueryReq {

    @ApiModelProperty(value = "工艺路线编号")
    private String processCode;
}