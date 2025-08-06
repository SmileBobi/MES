package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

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

    @ExcelIgnore
    private String id;

    /**
     * 日志类型
     */
    @ExcelIgnore
    private String logType;

    /**
     * 日志操作名称
     */
    @ExcelIgnore
    private String logName;

    /**
     * 客户端IP
     */
    @ExcelIgnore
    private String ip;

    /**
     * 请求参数
     */
    @ExcelProperty(value = "请求参数", index = 0)
    private String requestData;

    /**
     * 请求链接
     */
    @ExcelIgnore
    private String requestUrl;

    /**
     * 结果
     */
    @ExcelIgnore
    private Integer result;

    /**
     * 返回结果
     */
    @ExcelProperty(value = "结果描述", index = 1)
    private String responseData;

    /**
     * 异常描述
     */
    @ExcelIgnore
    private String errorMessage;

    /**
     * 异常堆栈信息
     */
    @ExcelIgnore
    private String errorStack;

    /**
     * 执行类名
     */
    @ExcelIgnore
    private String className;

    /**
     * 执行方法名
     */
    @ExcelIgnore
    private String methodName;

    @ExcelProperty(value = "开始时间", index = 2)
    private Date startTime;

    @ExcelIgnore
    private Date endTime;

    @ExcelIgnore
    private Long costMillis;

    @ExcelIgnore
    private String userId;

    @ExcelProperty(value = "用户名", index = 3)
    private String username;

    @ExcelIgnore
    private String userInfo;

}