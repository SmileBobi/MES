package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("车间")
public class UpdateWorkshopReq extends BaseWorkshopReq {

    @ApiModelProperty("车间编号")
    @NotBlank(message = "车间编号不能为空")
    private String workshopId;
}
