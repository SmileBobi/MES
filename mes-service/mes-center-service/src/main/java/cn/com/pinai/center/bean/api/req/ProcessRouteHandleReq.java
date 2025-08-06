package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel("操作工厂请求")
public class ProcessRouteHandleReq {

    @ApiModelProperty(value = "操作类型1:审核 2:反审核 3:删除")
    @NotNull(message = "操作类型不能为空")
    private Integer type;

    @ApiModelProperty(value = "ID")
    @NotNull(message = "工艺路线ID不能为空")
    private List<Long> ids;
}
