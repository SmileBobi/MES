package cn.com.pinai.user.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class LoginEntity {

    private String identification;

    private String password;

    private String type;

    private String equipmentId;
}
