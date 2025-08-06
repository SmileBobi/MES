package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * @author ljz
 * @date 2024/3/25 15:08
 */
@Data
public class CCDAutomationReturnDataEntity {

    /**
     * 序列号
     */
    private String sequence;

    /**
     * 上、下、左、右说明
     */
    private String tag;

}

