package cn.com.pinai.user.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class PermissionEntity extends ObjectEntity {

    private String permissionId;

    private String parentId;

    private String path;

    private String name;

    private String type;

    private String identification;
}
