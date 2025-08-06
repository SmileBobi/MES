package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * @author ljz
 * @date 2024/3/25 15:08
 */
@Data
public class LaserAutomationPointDataEntity {

    /**
     * 点位
     */
    private Integer serialNum;

    /**
     * 上、下、左、右说明
     */
    private String tag;

}

