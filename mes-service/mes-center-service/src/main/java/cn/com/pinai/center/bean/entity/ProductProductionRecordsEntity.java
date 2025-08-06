package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 * 产品生产记录表
 * </p>
 *
 * @author qek
 * @since 2022-03-15 14:23:26
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductProductionRecordsEntity extends ObjectEntity {


    private Integer id;

    /**
     * 物料产品编码
     */
    private String materialProductCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 机种编号
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 产品开始时间
     */
    private Date startTime;

    /**
     * 产品结束时间
     */
    private Date endTime;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    private Boolean unbindSign;

}