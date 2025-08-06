package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 不良品维修信息表
 */
@TableName(value = "t_defective_product_repair", autoResultMap = true)
@Data
public class DefectiveProductRepairDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 产品序列号
     */
    private String materialProductionCode;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 不良原因
     */
    private String reason;

}
