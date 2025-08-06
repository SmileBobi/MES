package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * C0015标签记录
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_c0015_label", autoResultMap = true)
public class C0015LabelDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 标签类别(1：内箱：NX，2：外箱：WX)
     */
    private String labelType;

    /**
     * 厂内料号
     */
    private String factoryMaterialNumber;

    /**
     * MPN
     */
    private String mpn;

    /**
     * 客户料号
     */
    private String customMaterialNumber;

    /**
     * 供应商代码
     */
    private String supplierCode;

    /**
     * 批次号
     */
    private String batchNumber;

    /**
     * 生产日期
     */
    private Date labelDate;

    /**
     * 包装数量
     */
    private Integer packagingQuantity;

    /**
     * 流水号
     */
    private String serialNumber;

    /**
     * PO
     */
    private String poNo;

}
