package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(description = "新增入参")
public class GaugeUpkeepAddReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;


    @ApiModelProperty(value = "当前开始保养时、治具使用次数")
    private Long useCount;


    @ApiModelProperty(value = "创建时间")
    private Date startTime;


    @ApiModelProperty(value = "更新时间")
    private Date endTime;
}