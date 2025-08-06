package cn.com.pinai.fm.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "创建导出任务")
public class FmExportTaskCreateReq extends CommonRequest {

    @ApiModelProperty(value = "导出任务标识")
    private String identifier;

    @ApiModelProperty(value = "参数，JSON串")
    private String param;

    @ApiModelProperty(value = "文件名")
    private String fileName;

}
