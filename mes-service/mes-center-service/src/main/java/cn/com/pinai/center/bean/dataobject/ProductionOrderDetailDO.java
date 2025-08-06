package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * <p>
 * 订单产品明细表
 * </p>
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
@Data
@TableName("t_production_order_detail")
public class ProductionOrderDetailDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 工序编码
     */
    private String procedureCode;

    /**
     * 工序名称
     */
    private String procedureName;

    /**
     * 计划数量
     */
    private Integer plannedQuantity;

    private Integer ngQuantity;

    private Integer okQuantity;

    private Boolean workReport;

    private String workReportNonScan;
}
