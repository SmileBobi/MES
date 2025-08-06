package cn.com.pinai.user.bean.entity;

import lombok.Data;

@Data
public class EmailLoginEntity {

    private String email;

    private String password;

    private String code;

    private String type;

    private String equipmentId;
}
