package cn.com.pinai.user.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.Date;

@Data
public class RoleEntity extends ObjectEntity {

    private String roleId;

    private String name;

    private Boolean enableState;

    private String description;

    private Date createTime;

    private Integer type;
}
