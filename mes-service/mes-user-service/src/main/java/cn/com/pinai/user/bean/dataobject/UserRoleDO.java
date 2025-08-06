package cn.com.pinai.user.bean.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户角色所做的
 *
 * @author pinai
 * @date 2021/12/27
 */
@Data
@TableName(value = "t_sys_user_role")
public class UserRoleDO {

    private String userId;

    private String roleId;
}
