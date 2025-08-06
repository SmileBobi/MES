package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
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
public class AndonDo extends BaseDO {

    @TableId(type = IdType.AUTO)
    private String id;
    private String andonNo;
    private String status;
    private String deviceId;
    private Date alarmTime;
    private Date signInTime;
    private String signInPersonalNo;
    private Date removeTime;
    private String removePersonalNo;
    private String signInDuration;
    private String dealDuration;
}
