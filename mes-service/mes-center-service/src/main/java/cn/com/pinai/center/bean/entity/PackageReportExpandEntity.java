package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 包装报工拓展箱号信息
 *
 * @author pinai
 * @date 2022/04/29
 */
@Data
public class PackageReportExpandEntity implements Serializable {

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    private String orderId;

    private String packageCode;

    /**
     * 完成的数量
     */
    private Integer accomplishQuantity;
    /**
     * 箱子容量
     */
    private Integer packageCapacity;
}
