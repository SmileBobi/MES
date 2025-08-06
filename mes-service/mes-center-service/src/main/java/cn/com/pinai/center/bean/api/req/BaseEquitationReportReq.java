package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Setter
@Getter
public class BaseEquitationReportReq extends CommonRequest {

    @ApiModelProperty("用户名信息")
    @NotBlank
    private String userId;
}
