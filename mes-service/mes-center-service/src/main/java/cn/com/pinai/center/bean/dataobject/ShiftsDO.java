package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 排班记录表
 */
@TableName(value = "t_shifts", autoResultMap = true)
@Data
public class ShiftsDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 日期
     */
    private Date shiftDate;

    /**
     * 班次类型 ('day' 表示白班，'night' 表示夜班)
     */
    private String shiftType;

    /**
     * 排班类型 ('marking' 表示喷码排班，'product' 表示生产排班)
     */
    private String shiftCategory;

    /**
     * 料号
     */
    private String materialCode;
}
