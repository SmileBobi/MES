package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.AlarmEntity;
import lombok.Data;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/29 11:14
 */
@Data
public class AlarmRes extends AlarmEntity {
    private String productLine;
    private String machineType;
    private Date alarmTime;
}
