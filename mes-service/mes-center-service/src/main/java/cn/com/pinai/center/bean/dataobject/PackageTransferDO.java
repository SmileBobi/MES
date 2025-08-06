package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
@Data
@TableName("t_package_transfer")
public class PackageTransferDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 单据编号
     */
    private String transferCode;

    /**
     * 订单id
     */
    private String orderId;

    /**
     * 新箱号
     */
    private String newPackage;

    /**
     * 旧箱号
     */
    private String oldPackage;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 新 物料编码 / 料号
     */
    private String newMaterialCode;

    /**
     * 旧 物料编码 / 料号
     */
    private String oldMaterialCode;

    /**
     * 状态:已审核、未审核
     */
    private Integer status;


}
