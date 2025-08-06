package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class UserEntity extends ObjectEntity {

    private String userId;

    private String nickname;

    private String phone;

}
