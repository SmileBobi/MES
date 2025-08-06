package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * TCO标签打印
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_label_print", autoResultMap = true)
public class LabelPrintDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String batchCode;

    private String materialCode;

    private Integer count;

    private Date addTime;

    private String fullInspection;

    private String visualInspection;

    private String lineType;

    private String classes;

    private String gng;

    private Date feedingTime;

    private Integer feedingCount;

}
