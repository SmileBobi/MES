package cn.com.pinai.user.bean.entity;

import lombok.Data;

import java.util.List;

@Data
public class UserDetailInfoEntity extends UserEntity {

    private List<String> permissions;

    private List<String> roles;
}
