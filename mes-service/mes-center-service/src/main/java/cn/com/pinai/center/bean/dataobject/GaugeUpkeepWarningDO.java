package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-12 11:35:07
 */
@Data
@TableName("t_gauge_upkeep_warning")
public class GaugeUpkeepWarningDO  {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 预警阈值
     */
    private Integer warningThreshold;

    /**
     * 当前阈值
     */
    private Integer currentThreshold;

    /**
     * 预警状态（1-已保养；0-预警中）
     */
    private Integer status;

    /**
     * 预警时间
     */
    private Date warningTime;

    /**
     * 预警时间
     */
    private String category;

}
