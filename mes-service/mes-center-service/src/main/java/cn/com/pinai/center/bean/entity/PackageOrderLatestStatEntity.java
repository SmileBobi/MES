package cn.com.pinai.center.bean.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 包装报工统计订单信息
 *
 * @author pinai
 * @date 2022/04/14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PackageOrderLatestStatEntity implements Serializable {

    /**
     * 订单id
     */
    private String orderId;

    /**
     * 物料代码
     */
    private String materialCode;

    /**
     * 完成的数量
     */
    private Integer accomplishQuantity;

    private Integer plannedQuantity;
}
