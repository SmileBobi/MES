package cn.com.pinai.user.bean.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("t_sys_role_permission")
@Data
public class RolePermissionDO {

    private String roleId;

    private String permissionId;

}
