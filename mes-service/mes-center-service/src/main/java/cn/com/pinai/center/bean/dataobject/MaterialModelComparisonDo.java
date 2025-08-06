package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * (MaterialModelComparison)实体类
 * @author LJZ
 * @date 2023/05/29 16:23
 */
@TableName("t_material_model_comparison")
@EqualsAndHashCode(callSuper = true)
@Data
public class MaterialModelComparisonDo extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 物料编码
     */
    private String code;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;
    /**
     * 物料名称
     */
    private String name;
    /**
     * TCO型号
     */
    private String model;
    /**
     * 条码长度限制
     */
    private Integer length;
}
