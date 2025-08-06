package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:48
 */
@TableName(value = "t_alarm", autoResultMap = true)
@Data
public class AlarmDo extends BaseDO {

    @TableId(type = IdType.AUTO)
    private String id;

    private String code;
    private String description;
    private String deviceId;
    private Date alarmTime;
    private String andonId;
    private String origin;
}
