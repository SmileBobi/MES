package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 机器类型查询实体
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
public class MachineTypeQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeId;

    @Query(field = "machine_type_id", queryType = QueryType.IN)
    private List<String> machineTypeIds;

    @Query(queryType = QueryType.LIKE)
    private String workshopId;

    @Query(queryType = QueryType.LIKE)
    private String createUser;

    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
