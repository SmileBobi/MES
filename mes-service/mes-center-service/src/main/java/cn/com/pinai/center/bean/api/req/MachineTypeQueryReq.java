package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("机种查询")
public class MachineTypeQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "机种名称")
    private String name;

    @ApiModelProperty(value = "机种编号")
    private String machineTypeId;

    @ApiModelProperty(value = "车间编号")
    private String workshopId;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;
}
