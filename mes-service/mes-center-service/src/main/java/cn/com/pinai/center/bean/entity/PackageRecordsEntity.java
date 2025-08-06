package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-21 10:03:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class PackageRecordsEntity extends ObjectEntity {


    private Integer id;

    /**
     * 料号
     */
    private String materialCode;

    /**
     * 箱号
     */
    private String packageCode;

    /**
     * 箱子容量
     */
    private Integer packageCapacity;

    /**
     * 完成数量
     */
    private Integer accomplishQuantity;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * 状态
     */
    private Integer status;

    public PackageRecordsEntity(Integer packageCapacity,String materialCode) {
        this.packageCapacity = packageCapacity;
        this.materialCode=materialCode;
    }

}