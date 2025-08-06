package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * C0002标签记录
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_c0002_label", autoResultMap = true)
public class C0002LabelDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 标签类别(1：内箱,2：外箱)
     */
    private String labelType;
    /**
     * Leed Free From
     */
    private String leedFreeFrom;
    /**
     * To
     */
    private String destination;
    /**
     * PKG.ID
     */
    private String pkgId;
    /**
     * PURCHASE.PR.DER.OR
     */
    private String derOr;
    /**
     * 厂内料号
     */
    private String factoryMaterialNumber;
    /**
     * 客户料号
     */
    private String customMaterialNumber;
    /**
     * 标签日期
     */
    private Date labelDate;
    /**
     * 发货数量
     */
    private Integer deliveryQuantity;
    /**
     * 整箱数量
     */
    private Integer packageQuantity;
    /**
     * 内箱数量
     */
    private Integer innerBoxQuantity;
    /**
     * 最小包装数量
     */
    private Integer minPackagingQuantity;
    /**
     * 当前箱
     */
    private Integer currentPackage;
    /**
     * 总箱数
     */
    private Integer totalBoxNumber;
    /**
     * 是否报税(1：是，2：否)
     */
    private String isBond;

}
