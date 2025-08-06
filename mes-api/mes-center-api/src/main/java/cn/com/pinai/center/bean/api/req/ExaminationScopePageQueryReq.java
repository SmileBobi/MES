package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "考察范围信息分页查询")
public class ExaminationScopePageQueryReq extends PageQueryRequest {

    @ApiModelProperty("范围编码")
    private String scopeId;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty("范围名称")
    private String scopeName;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}
