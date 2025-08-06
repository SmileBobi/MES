package cn.com.pinai.fm.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "导入导入任务分页查询入参")
public class FmImportExportPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "任务ID")
    private String fmTaskId;

    @ApiModelProperty(value = "任务类型")
    private Integer taskType;

}
