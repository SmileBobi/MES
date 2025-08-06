package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import java.util.Date;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 物料产品表
* </p>
*
* @author linpl
* @since 2022-01-12 19:45:54
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialProductEntity extends ObjectEntity {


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