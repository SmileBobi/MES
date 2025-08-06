package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * pda出货标签追溯
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_pda_shipping_label", autoResultMap = true)
public class ShippingLabelDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 客户id
     */
    private String customId;
    /**
     *厂内标签编码
     */
    private String factoryCode;
    /**
     *客户标签编码
     */
    private String customCode;
    /**
     *客户料号
     */
    private String customMaterialCode;
    /**
     *客户批次号
     */
    private String customBatchCode;
    /**
     *卷盘号
     */
    private String reelCode;
    /**
     *类型
     */
    private String type;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 发货数量
     */
    private Integer shipmentQuantity;

}
