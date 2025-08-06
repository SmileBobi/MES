package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(value = "工艺路线编辑入参")
public class ProcessRouteEditReq extends CommonRequest {

    @ApiModelProperty(value = "单据编号")
    @NotNull
    private String code;


    @ApiModelProperty(value = "工艺名称")
    @NotNull
    private String name;


    @ApiModelProperty(value = "工序步骤数")
    @NotNull
    private Integer stepNum;


    @ApiModelProperty(value = "物料编号")
    @NotNull
    private String materialCode;


    @ApiModelProperty(value = "物料编号")
    private List<PrWorkProcedureEditReq> workProcedures;

}