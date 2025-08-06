package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "客户信息")
public class CustomAddReq extends CommonRequest {

    @ApiModelProperty(value = "客户ID", required = true)
    @NotBlank(message = "客户不能为空")
    @Length(max = 32, message = "客户ID不能超过32位")
    private String customId;

}
