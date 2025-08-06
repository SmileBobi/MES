package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 生产线的实体
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
public class ProductionLineQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.EQ)
    private String machineTypeId;

    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(queryType = QueryType.LIKE)
    private String productionLineId;

    @Query(queryType = QueryType.LIKE)
    private String createUser;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
