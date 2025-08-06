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
public class AlarmEntity extends ObjectEntity {
    private String id;
    private String code;
    private String description;
    private String deviceId;
    private Date alarmTime;
    private String andonId;
    private String origin;
}
