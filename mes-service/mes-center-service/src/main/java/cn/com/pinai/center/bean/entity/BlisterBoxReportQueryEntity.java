package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* 吸塑盒报工表
* </p>
*
* @author pinai
* @since 2023-06-20 08:47:25
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class BlisterBoxReportQueryEntity extends ObjectEntity {

    /**
     * 原材料批次
     */
    @Query(queryType = QueryType.LIKE)
    private String rawMaterialBatch;

    /**
     * 设备名称
     */
    @Query(queryType = QueryType.LIKE)
    private String equipmentName;

    /**
     * 报工结果【1-OK;0-NG】
     */
    @Query(queryType = QueryType.EQ)
    private Integer result;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    /**
     * 操作人
     */
    private String createNickname;


    @Query(field = "operation_time", queryType = QueryType.BETWEEN)
    private List<Date> operationTimeInterval;

}