package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "角色输入信息")
public class RoleOutInfo extends CommonOutput {

    private String roleId;

    private String name;

    private Integer type;

    private Boolean enableState;

    private String description;

    private Date createTime;
}
