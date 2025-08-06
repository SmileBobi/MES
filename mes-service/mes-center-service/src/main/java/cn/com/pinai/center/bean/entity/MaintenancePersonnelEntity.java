package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:48
 */
@Data
public class MaintenancePersonnelEntity extends ObjectEntity {
    private String id;
    private String personalNo;
    private String name;
    private String extra;
    private String personType;
}
