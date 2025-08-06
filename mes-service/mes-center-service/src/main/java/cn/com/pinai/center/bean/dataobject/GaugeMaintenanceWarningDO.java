package cn.com.pinai.center.bean.dataobject;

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
@TableName("t_gauge_maintenance_warning")
public class GaugeMaintenanceWarningDO {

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
     * 开始维修时间
     */
    private Date maintenanceStartTime;

    /**
     * 超时时长
     */
    private Integer timeoutDuration;

    /**
     * 预警状态（1-已完成；0-预警中）
     */
    private Integer status;

    /**
     * 预警时间
     */
    private Date warningTime;

}
