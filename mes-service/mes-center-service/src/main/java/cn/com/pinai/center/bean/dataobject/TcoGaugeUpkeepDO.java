package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
@Data
@TableName("t_tco_gauge_upkeep")
public class TcoGaugeUpkeepDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 当前开始保养时、治具使用次数
     */
    private Long useCount;

    /**
     * 创建时间
     */
    private Date startTime;

    /**
     * 更新时间
     */
    private Date endTime;


    @TableField(fill = FieldFill.INSERT)
    protected String createUser;


    @TableLogic
    protected Date deleted;
}
