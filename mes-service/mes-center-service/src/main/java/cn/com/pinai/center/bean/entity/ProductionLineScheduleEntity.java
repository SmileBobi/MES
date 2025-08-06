package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProductionLineScheduleEntity implements Serializable {

    /**
     * 产线编码
     */
    private String productionLineId;

    /**
     * 产线
     */
    private String productionLineName;

    /**
     * 工序编码
     */
    private String procedureId;

    /**
     * 班次
     */
    private String shift;

    /**
     * 人时效率
     */
    private Integer humanEfficiency;

    /**
     * 人力
     */
    private Integer manpower;

    /**
     * 负责人
     */
    private String leader;
}
