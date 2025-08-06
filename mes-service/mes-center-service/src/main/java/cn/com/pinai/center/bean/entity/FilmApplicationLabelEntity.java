package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class FilmApplicationLabelEntity extends ObjectEntity {

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 日期
     */
    private String date;

    /**
     * 批次号
     */
    private String batchNumber;

    /**
     * 条码
     */
    private String code;

}
