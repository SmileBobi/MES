package cn.com.pinai.core.bean;

import cn.com.pinai.core.bean.entity.UserSessionEntity;
import cn.com.pinai.core.constant.ResultType;
import cn.com.pinai.core.exception.BaseException;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OperationLog implements Serializable {
    private static final long serialVersionUID = -5606865665592482762L;
    private Long id;

    /**
     * 日志类型
     */
    private String logType;

    /**
     * 日志操作名称
     */
    private String logName;

    /**
     * IP地址
     */
    private String ip;

    /**
     * 请求参数
     */
    private List<Object> requestData;

    /**
     * 请求地址
     */
    private String requestUrl;

    /**
     * 相应结果
     */
    private ResultType result;

    /**
     * 响应数据
     */
    private Object responseData;

    /**
     * 接口异常
     */
    private Throwable throwable;

    /**
     * 类名
     */
    private String className;

    /**
     * 方法名
     */
    private String methodName;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.S", timezone = "GMT+8")
    private Date startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.S", timezone = "GMT+8")
    private Date endTime;

    /**
     * 耗时，毫秒
     */
    private Long costMillis;

    private UserSessionEntity userSessionEntity;

}
