package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * C0001标签记录
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_c0001_label", autoResultMap = true)
public class C0001LabelDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 标签类别(1：内箱：金属，2：内箱：金属+PI，3：外箱)
     */
    private String labelType;

    /**
     * partNo
     */
    private String partNo;

    /**
     * from
     */
    private String origin;

    /**
     * to
     */
    private String destination;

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
     * 数量
     */
    private Integer quantity;

    /**
     * 流水号
     */
    private String serialNumber;

}
