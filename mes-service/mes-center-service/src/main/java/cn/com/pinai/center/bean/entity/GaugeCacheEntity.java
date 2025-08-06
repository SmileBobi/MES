package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.util.List;

/**
 *
 * @author sw
 * @date 2022/07/31
 */
@Data
public class GaugeCacheEntity{

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 治具单次使用上限
     */
    private Integer upperLimit;

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 料号
     */
    private String materialCode;

    /**
     * 序列号集
     */
    private List<String> productionCodes;
}