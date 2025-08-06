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
* 
* </p>
*
* @author pinai
* @since 2022-04-21 10:03:33
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class PackageRecordsQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 箱号
     */
    @Query
    private String packageCode;

//    @Query(queryType = QueryType.IN, field = "package_code")
//    private List<String> packageCodes;

    /**
     * 箱子容量
     */
    @Query
    private Integer packageCapacity;

    /**
     * 完成数量
     */
    @Query
    private Integer accomplishQuantity;

    /**
     * 操作人
     */
    @Query
    private String operationUser;

    /**
     * 操作时间
     */
    @Query
    private Date operationTime;

    /**
     * 状态
     */
    private Integer status;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}