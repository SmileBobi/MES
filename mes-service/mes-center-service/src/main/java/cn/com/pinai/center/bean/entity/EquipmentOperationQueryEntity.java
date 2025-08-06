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
* 
* </p>
*
* @author 
* @since 2022-01-11 20:06:35
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class EquipmentOperationQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 操作编号
     */
    @Query
    private String operationId;

    /**
     * 设备编号
     */
    @Query
    private String equipmentId;

    /**
     * 状态:已经绑定、解除绑定
     */
    @Query
    private Integer status;

    @Query
    private String createUserId;

    /**
     * 修改人编号
     */
    @Query
    private String updateUserId;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}