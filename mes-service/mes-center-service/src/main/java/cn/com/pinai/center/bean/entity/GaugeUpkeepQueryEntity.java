package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
* <p>
* 
* </p>
*
* @author pinai
* @since 2022-04-27 15:17:08
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeUpkeepQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 治具编号
     */
    @Query
    private String gaugeCode;

    /**
     * 当前开始保养时、治具使用次数
     */
    @Query
    private Long useCount;

    /**
     * 创建时间
     */
    @Query
    private Date startTime;

    /**
     * 更新时间
     */
    @Query
    private Date endTime;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}