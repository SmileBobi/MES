package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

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
@TableName("t_product_production_records")
public class ProductProductionRecordsDO {

    @TableId(value = "id", type = IdType.AUTO)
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
