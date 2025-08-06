package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("车间查询")
public class WorkshopQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "车间名称")
    private String name;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "工厂编号")
    private String factoryId;

    @ApiModelProperty(value = "车间编号")
    private String workshopId;

    @ApiModelProperty(value = "审核状态")
    private Integer status;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}
