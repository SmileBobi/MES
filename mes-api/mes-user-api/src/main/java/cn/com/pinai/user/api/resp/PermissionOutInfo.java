package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(value = "权限输入信息")
public class PermissionOutInfo extends CommonOutput {

    private String permissionId;

    private String parentId;

    private String name;

    private Boolean status;
}
