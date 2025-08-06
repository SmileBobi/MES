package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AndonEntity;
import lombok.Data;

import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/29 15:02
 */
@Data
public class AndonRes extends AndonEntity {
    private String machineType;
    private String productLine;
    private String signInPersonalName;
    private String removePersonalName;
    List<AlarmEntity> alarmResList;
}
