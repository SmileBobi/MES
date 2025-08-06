package cn.com.pinai.log.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * <p>
 * 日志表
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
@Data
@TableName("t_uac_log")
public class UacLogDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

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

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Long costMillis;

    private String userId;

    private String username;

    private String userInfo;


}
