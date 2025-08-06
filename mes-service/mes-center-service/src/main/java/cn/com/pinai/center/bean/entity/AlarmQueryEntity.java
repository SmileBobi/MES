package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 9:05
 */
@Data
public class AlarmQueryEntity extends PageQueryEntity {
    @Query(queryType = QueryType.EQ)
    private String id;

    /**
     * 宕机编码
     */
    @Query(queryType = QueryType.LIKE)
    private String code;

    /**
     * 宕机注释
     */
    @Query(queryType = QueryType.LIKE)
    private String description;

    /**
     * 设备编码
     */
    @Query(queryType = QueryType.LIKE)
    private String deviceId;

    private String productLine;

    /**
     * 机种
     */
    private String machineType;

    @Query(queryType = QueryType.EQ)
    private String andonId;

    @Query(queryType = QueryType.EQ)
    private String origin;

    /**
     * 发起时间
     */
    @Query(field = "alarm_time", queryType = QueryType.BETWEEN)
    private List<Date> alarmTimeInterval;

    /**
     * 开始时间
     */
    private Date alarmTimeStart;
    /**
     * 结束时间
     */
    private Date alarmTimeEnd;
}
