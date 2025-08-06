package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * TCO投料
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_tco_feeding", autoResultMap = true)
public class TcoInsideFeedingDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String materialCode;

    private Date addTime;

    private String finishedProductMaterialCode;

    private String shipmentItemNo;

    private String model;

    private String productionLine;

    private String classes;

    private Integer count;

    /**
     * 确认状态：1. 已确认   2. 未确认
     */
    private Integer confirmStatus;

    private Date confirmTime;

    private String confirmUser;

    private Date createTime;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 订单数量
     */
    private Integer orderQuantity;
}
