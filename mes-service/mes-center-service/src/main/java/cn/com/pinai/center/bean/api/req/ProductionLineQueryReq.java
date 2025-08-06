package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("生产线查询")
public class ProductionLineQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "生产线名称")
    private String name;

    @ApiModelProperty(value = "生产线编号")
    private String productionLineId;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "机种编号")
    private String machineTypeId;

    @ApiModelProperty(value = "创建用户")
    private String createUser;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}
