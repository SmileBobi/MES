package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 目标产量表
* </p>
*
* @author linpl
* @since 2022-03-10 10:08:01
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class TargetYieldQueryEntity extends ObjectEntity {

    /**
     * 单据编码
     */
    @Query(queryType = QueryType.LIKE)
    private String yieldId;

    @Query
    private String machineTypeId;

    @Query
    private LocalDate attendanceDate;

    /**
     * 考勤日期
     */
    @Query(field = "attendance_date", queryType = QueryType.BETWEEN)
    private List<LocalDate> attendanceDateInterval;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    @Query(queryType = QueryType.EQ)
    private Integer status;

    /**
     * 机种名称
     */
    @Query(queryType = QueryType.LIKE)
    private String machineTypeName;

    /**
     * A-白班，B-夜班
     */
    @Query(queryType = QueryType.EQ)
    private String shift;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}