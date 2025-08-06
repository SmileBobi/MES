package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "分页查询入参")
public class GaugeMaintenanceItemsPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "维修项内容")
    private String content;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}