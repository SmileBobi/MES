package cn.com.pinai.user.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class UserEntity extends ObjectEntity {

    private String userId;

    private String nickname;

    private String password;

    private Integer status;

    private String statusDesc;

    private String phone;

    // 邮箱
    private String email;
    // 登录次数
    private Integer loginAttempts;
    // 锁定状态(0-未锁定；1-锁定)
    private Integer locked;
}
