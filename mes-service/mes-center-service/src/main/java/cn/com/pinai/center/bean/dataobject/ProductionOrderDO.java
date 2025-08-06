package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.center.bean.entity.ProcessRouteDetailsEntity;
import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 生产订单做
 *
 * @author pinai
 * @date 2021/12/22
 */
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_production_order", autoResultMap = true)
@Data
public class ProductionOrderDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String orderId;

    private String parentOrderId;

    private Date certificateTime;

    private Integer status;

    private Integer closeStatus;

    private String processRouteCode;

    private String machineTypeId;

    private String machineTypeName;

    private String materialCode;

    private String materialName;

    private String workCenterName;

    private Integer plannedQuantity;

    private Integer accomplishQuantity;

    private String unit;

    private Integer relaxationQuantity;

    /**
     * 订单类别(1-NPI；2-量产)
     */
    private String orderType;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private ProcessRouteDetailsEntity processDetails;

}
