package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 * 冶具良率预警
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeYieldWarningEntity extends ObjectEntity {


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

    /**
     * 当前OK数量
     */
    private Integer currentOkCount;

    /**
     * 当前NG数量
     */
    private Integer currentNgCount;

    /**
     * 预警时间
     */
    private Date warningTime;

}