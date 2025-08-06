package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "生产生产记录查询入参")
public class ProductProductionRecordsQueryReq extends CommonRequest {

    @ApiModelProperty(value = "机种编号")
    private String machineTypeId;

    @ApiModelProperty(value = "完成时间区间")
    private List<Date> completeTimeInterval;

}
