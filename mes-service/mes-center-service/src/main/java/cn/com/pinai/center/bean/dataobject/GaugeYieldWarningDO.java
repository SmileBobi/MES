package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 冶具良率预警
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Data
@TableName("t_gauge_yield_warning")
public class GaugeYieldWarningDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 预警编码
     */
    private String warningId;

    /**
     * 冶具编码
     */
    private String gaugeCode;

    /**
     * 冶具名称
     */
    private String gaugeName;

    /**
     * 良率下限
     */
    private Integer yieldLimit;

    /**
     * 当前良率
     */
    private Integer currentYield;

    private Integer currentOkCount;

    private Integer currentNgCount;

    /**
     * 预警时间
     */
    private LocalDateTime warningTime;


}
