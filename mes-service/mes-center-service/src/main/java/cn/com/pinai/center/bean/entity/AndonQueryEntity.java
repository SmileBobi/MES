package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:48
 */
@TableName(value = "t_andon", autoResultMap = true)
@Data
public class AndonQueryEntity extends PageQueryEntity {
    private String id;
    private String andonNo;
    private String status;
    private String machineType;
    private String deviceId;
    private Date alarmStartTime;
    private Date alarmEndTime;
    private String signInPersonalNo;
    private String removePersonalNo;
    private String signInDurationFrom;
    private String signInDurationTo;
    private String dealDurationFrom;
    private String dealDurationTo;

    private List<Date> alarmTimeInterval;
}
