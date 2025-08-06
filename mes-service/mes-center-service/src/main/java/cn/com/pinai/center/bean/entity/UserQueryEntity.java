package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.List;

@Data
public class UserQueryEntity extends ObjectEntity {

    private List<String> userIds;

}
