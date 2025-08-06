package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "客户信息分页查询")
public class CustomPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "客户号")
    private String customId;

    @ApiModelProperty(value = "单据编号")
    private String code;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}
