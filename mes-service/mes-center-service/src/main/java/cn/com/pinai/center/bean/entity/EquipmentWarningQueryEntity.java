package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* 设备异常查询
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class EquipmentWarningQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    @Query(queryType = QueryType.LIKE)
    private String equipmentName;

    @Query(queryType = QueryType.EQ)
    private Integer warningType;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "warning_time", queryType = QueryType.BETWEEN)
    private List<Date> warningTimeInterval;

    private String createUserName;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}