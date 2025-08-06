package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel("操作物料TCO型号对照请求")
public class MaterialModelComparisonHandleReq {

    @ApiModelProperty(value = "操作类型1:审核 2:反审核 3:删除")
    @NotNull(message = "操作类型不能为空")
    private Integer type;

    @ApiModelProperty(value = "ID")
    @NotNull(message = "ID不能为空")
    private List<Long> ids;
}
