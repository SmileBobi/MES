package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 生产看板配置表
* </p>
*
* @author linpl
* @since 2022-03-15 14:35:24
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductionKanbanQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 看板ID
     */
    @Query
    private String kanbanId;

    /**
     * 机种编码
     */
    @Query
    private String machineTypeId;

    /**
     * 机种名称
     */
    @Query
    private String machineTypeName;

    /**
     * 看板日期（对应考勤日期）
     */
    @Query
    private LocalDate kanbanDate;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    /**
     * 创建用户名
     */
    private String createUserNickname;

}