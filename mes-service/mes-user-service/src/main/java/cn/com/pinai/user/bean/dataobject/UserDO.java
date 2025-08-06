package cn.com.pinai.user.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_sys_user")
public class UserDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String userId;

    private String nickname;

    private String password;

    private String phone;

    private Integer status;

    // 邮箱
    private String email;
    // 登录次数
    private Integer loginAttempts;
    // 锁定状态(0-未锁定；1-锁定)
    private Integer locked;
}
