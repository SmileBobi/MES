package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class WorkProcedureWarningStatisticsEntity extends ObjectEntity {

    private Long id;

    /**
     * 工序编码
     */
    private String code;

    /**
     * 工序名称
     */
    private String name;

    /**
     * 机种编码
     */
    private String machineCode;

    /**
     * 机种名称
     */
    private String machineName;

    /**
     * 良率预警值下限
     */
    private Double lowLimit;

    /**
     * 良率值
     */
    private Double warningValue;

    /**
     * 良品数
     */
    private Integer okNumber;

    /**
     * 不良数
     */
    private Integer ngNumber;

    /**
     * 是否预警
     */
    private Integer isWarning;

    /**
     * 是否预警
     */
    private String warningFlag;

    /**
     * 取值时间段
     */
    private String valuePeriod;



}
