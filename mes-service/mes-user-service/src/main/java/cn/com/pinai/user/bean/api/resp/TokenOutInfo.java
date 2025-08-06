package cn.com.pinai.user.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(value = "用户token信息")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TokenOutInfo extends CommonOutput {

    @ApiModelProperty(value = "token key", required = true)
    private String tokenName;

    @ApiModelProperty(value = "token值", required = true)
    private String tokenValue;

    @ApiModelProperty(value = "用户ID", required = true)
    private String userId;

    @ApiModelProperty(value = "昵称", required = true)
    private String nickname;

}
