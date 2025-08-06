package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class WorkProcedureWarningDayStatisticsEntity extends ObjectEntity {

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
     * 预警次数
     */
    private Integer warningCount;

    /**
     * 良品数
     */
    private Long okNumber;

    /**
     * 不良数
     */
    private Long ngNumber;

    /**
     * 不良率值
     */
    private Double warningNgValue;



}
