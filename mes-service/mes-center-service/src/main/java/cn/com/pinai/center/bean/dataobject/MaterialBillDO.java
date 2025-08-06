package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>
 * 物料清单表
 * </p>
 *
 * @author pinai
 * @since 2023-05-30 09:23:14
 */
@Data
@TableName("t_material_bill")
public class MaterialBillDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * TCO物料编码
     */
    private String tcoMaterialCode;

    /**
     * TCO物料名称
     */
    private String tcoMaterialName;

    /**
     * 用量
     */
    private BigDecimal dosage;

    /**
     * 单位
     */
    private String company;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;


}
