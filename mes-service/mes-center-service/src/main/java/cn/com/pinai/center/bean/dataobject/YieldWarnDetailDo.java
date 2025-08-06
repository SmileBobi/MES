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
 * @Date: create in 2023/2/8 15:53
 */
@TableName(value = "t_yield_warn_detail", autoResultMap = true)
@Data
public class YieldWarnDetailDo extends BaseDO {
    @TableId(type = IdType.AUTO)
    private String id;

    private String warnId;
    private String materialProductionCode;
    private String equipmentId;
    private String gaugeId;
    private String result;
    private Date reportTime;
}
