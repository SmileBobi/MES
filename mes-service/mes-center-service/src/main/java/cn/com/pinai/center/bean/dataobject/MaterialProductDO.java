package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 物料产品表
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 19:45:54
 */
@Data
@TableName("t_material_product")
public class MaterialProductDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料产品编码
     */
    private String materialProductCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 当前工序编码
     */
    private String currentProcedure;

    /**
     * 包装箱类型 / 箱号
     */
    private String packageType;


}
