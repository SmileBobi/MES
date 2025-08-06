package cn.com.pinai.center.bean.api.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class CCDImageDataEntity implements Serializable  {

    /**
     * 序号
     */
    private Integer serialNum;
    /**
     * 图片地址
     */
    private String fileAddress;
    /**
     * 图片判断结果
     */
    private Integer result;
}
