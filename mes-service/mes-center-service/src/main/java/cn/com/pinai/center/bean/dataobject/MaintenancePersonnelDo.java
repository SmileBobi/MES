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
@TableName(value = "t_maintenance_personnel", autoResultMap = true)
@Data
public class MaintenancePersonnelDo extends BaseDO {

    @TableId(type = IdType.AUTO)
    private String id;
    private String personalNo;
    private String name;
    private String extra;
    private String personType;
}
