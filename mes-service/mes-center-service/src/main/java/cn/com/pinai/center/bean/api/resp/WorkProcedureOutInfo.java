package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "工艺路线工序出参")
public class WorkProcedureOutInfo{

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;
}