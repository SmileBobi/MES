package cn.com.pinai.center.bean.api.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class ResistanceDataEntity implements Serializable {

    /**
     * 电阻名称
     */
    private String name;
    /**
     * 电阻值
     */
    private Double resistance;
    /**
     * 电阻上限
     */
    private Double upperLimit;
    /**
     * 电阻下限
     */
    private Double lowerLimit;
    /**
     * 电阻差值
     */
    private Double difference;
}
