package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 工站良率预警
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Data
@TableName("t_station_yield_warning")
public class StationYieldWarningDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 预警编码
     */
    private String warningId;

    /**
     * 工站名称
     */
    private String stationName;

    /**
     * 不良率
     */
    private Double defectRate;

    /**
     * 当前OK数量
     */
    private Integer currentOkCount;

    /**
     * 当前NG数量
     */
    private Integer currentNgCount;

    /**
     * 统计时间
     */
    private Date statisticsTime;

    /**
     * 报工类型
     */
    private String reportType;

    /**
     * 更新时间
     */
    private Date updateTime;

}
