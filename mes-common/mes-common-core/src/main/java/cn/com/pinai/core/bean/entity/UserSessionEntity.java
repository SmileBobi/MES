package cn.com.pinai.core.bean.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class UserSessionEntity implements Serializable {

    private String userId;

    private String username;

    private String status;

    private List<String> permissions;

    private List<String> roles;

    private EquipmentBindEntity equipmentBindInfo;

}
