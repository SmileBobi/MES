package cn.com.pinai.center.bean.api.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class CCDAutomationImageDataEntity implements Serializable {

    /**
     * 点位
     */
    private Integer serialNum;
    /**
     * 上、下、左、右说明
     */
    private String tag;
    /**
     * 图片地址
     */
    private String fileAddress;
    /**
     * 图片判断结果
     */
    private Integer result;
}
