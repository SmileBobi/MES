package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "前制程订单关联删除入参")
public class PreProcessOrderRelationDelReq{

    @ApiModelProperty(value = "ids")
    private List<Long> ids;
}