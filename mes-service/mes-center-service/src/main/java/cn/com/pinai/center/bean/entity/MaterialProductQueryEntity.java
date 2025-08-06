package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import java.util.Date;
import java.util.List;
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
public class MaterialProductQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料产品编码
     */
    @Query
    private String materialProductCode;

    /**
     * 物料编码
     */
    @Query
    private String materialCode;

    /**
     * 订单ID
     */
    @Query
    private String orderId;

    /**
     * 当前工序编码
     */
    @Query
    private String currentProcedure;

    /**
     * 包装箱类型 / 箱号
     */
    @Query
    private String packageType;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}