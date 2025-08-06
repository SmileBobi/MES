package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("车间")
public class BaseWorkshopReq extends CommonRequest {

    @ApiModelProperty("车间名称")
    @NotBlank(message = "车间名称不能为空")
    private String name;

    @ApiModelProperty("车间备注")
    private String remark;

    @ApiModelProperty("所属工厂")
    @NotBlank(message = "所属工厂不能为空")
    private String factoryId;

    @ApiModelProperty("审核状态")
    @NotNull(message = "审核状态不能为空")
    private Integer status;

    @Override
    public void checkInput() {
        super.checkInput();
        ReviewStatusEnum statusEnum = ReviewStatusEnum.getEnumByStatus(status);

    }
}
