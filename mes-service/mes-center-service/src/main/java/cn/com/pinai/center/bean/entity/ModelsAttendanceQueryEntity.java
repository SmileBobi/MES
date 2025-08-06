package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
* <p>
* 机种每日出勤表
* </p>
*
* @author linpl
* @since 2022-03-08 13:57:52
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ModelsAttendanceQueryEntity extends ObjectEntity {

    /**
     * 考勤编码
     */
    @Query
    private String attendanceId;

    /**
     * 考勤日期
     */
    @Query
    private LocalDate attendanceDate;

    @Query(field = "attendance_date", queryType = QueryType.BETWEEN)
    private List<LocalDate> attendanceDateInterval;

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
     * 班次【A、B】
     */
    @Query
    private String shift;

    /**
     * 应到人数
     */
    @Query
    private Integer supposedNum;

    /**
     * 实到人数
     */
    @Query
    private Integer actualNum;

    /**
     * 状态【1-已审核；2-未审核】
     */
    @Query
    private Integer status;

    /**
     * 审核人
     */
    @Query
    private String auditor;

    /**
     * 审核时间
     */
    @Query
    private Date auditTime;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createUserNickname;

}