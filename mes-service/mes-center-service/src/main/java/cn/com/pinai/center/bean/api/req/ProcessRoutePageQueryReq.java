package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "工艺路线查询入参")
public class ProcessRoutePageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "单据编号")
    private String code;

    @ApiModelProperty(value = "工艺名称")
    private String name;

    @ApiModelProperty(value = "物料编号")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;

    @ApiModelProperty(value = "创建用户")
    private String createNickname;

    @ApiModelProperty(value = "创建时期区间")
    private List<Date> createTimeInterval;
}