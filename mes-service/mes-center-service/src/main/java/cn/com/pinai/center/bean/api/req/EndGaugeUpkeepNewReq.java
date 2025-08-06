package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(description = "治具结束保养入参")
public class EndGaugeUpkeepNewReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;


    @ApiModelProperty(value = "保养项")
    @NotNull(message = "保养项不能为空")
    private List<Integer> upkeepItems;


}