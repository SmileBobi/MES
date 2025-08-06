package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "箱号绑定工序出参")
public class WorkProcedureOutput extends CommonOutput {

    @ApiModelProperty(value = "工序code")
    private String workProcessCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcessName;

    @ApiModelProperty(value = "报工类型")
    private String reportType;
}