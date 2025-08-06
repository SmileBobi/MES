package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "吸塑盒报工表分页查询入参")
public class BlisterBoxReportPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "原材料批次")
    private String rawMaterialBatch;

    @ApiModelProperty(value = "设备")
    private String equipmentName;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "操作人昵称")
    private String createNickname;

    @ApiModelProperty(value = "操作时间")
    private List<Date> operationTimeInterval;

}