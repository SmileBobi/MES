package cn.com.pinai.log.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 日志表
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class UacLogQueryEntity extends ObjectEntity {

    /**
     * 请求参数
     */
    private String requestData;

    /**
     * api（请求链接、请求方法、请求接口）
     */
    private String api;

    /**
     * 结果
     */
    private Integer result;

    /**
     * 返回结果
     */
    private String responseData;

    /**
     * 开始时间区间
     */
    private List<Date> startTimeInterval;

    /**
     * 用户（用户ID或用户名）
     */
    private String user;

}