package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "用户基本信息")
public class UserOutInfo extends CommonOutput {

    private String userId;

    private String nickname;

    private Integer status;

    private String statusDesc;

    private String phone;

    private String email;
    private Integer loginAttempts;
    @ApiModelProperty(value = "锁定状态(0-未锁定；1-锁定)")
    private Integer locked;

    protected Date createTime;

    protected Date updateTime;
}
