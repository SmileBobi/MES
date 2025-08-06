package cn.com.pinai.log.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;

import java.time.LocalDateTime;
import java.util.Date;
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
public class UacLogEntity extends ObjectEntity {

    private String id;

    /**
     * 日志类型
     */
    private String logType;

    /**
     * 日志操作名称
     */
    private String logName;

    /**
     * 客户端IP
     */
    private String ip;

    /**
     * 请求参数
     */
    private String requestData;

    /**
     * 请求链接
     */
    private String requestUrl;

    /**
     * 结果
     */
    private Integer result;

    /**
     * 返回结果
     */
    private String responseData;

    /**
     * 异常描述
     */
    private String errorMessage;

    /**
     * 异常堆栈信息
     */
    private String errorStack;

    /**
     * 执行类名
     */
    private String className;

    /**
     * 执行方法名
     */
    private String methodName;

    private Date startTime;

    private Date endTime;

    private Long costMillis;

    private String userId;

    private String username;

    private String userInfo;

}