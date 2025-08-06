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
@TableName(value = "t_feeding", autoResultMap = true)
public class TcoFeedingDO extends BaseLogicDO {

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
    /**
     * 铜片类别
     */
    private String copperPlateModel;
    /**
     * 已打印数量
     */
    private Integer printedQuantity;
    /**
     * 已消耗数量
     */
    private Integer deductionOfRemainingQuantity;
    /**
     * 产线编号
     */
    private String productionLineId;
    /**
     * 摆TCO数
     */
    private Integer swingTco;
    /**
     * 手动摆TCO数
     */
    private Integer handSwingTco;
    /**
     * NG数量
     */
    private Integer ngCount;

}
