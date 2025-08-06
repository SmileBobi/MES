package cn.com.pinai.log.bean.es;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.io.Serializable;
import java.util.Date;

@Document(indexName = "api-log")
@Data
public class UacLogEs implements Serializable {

    @Id
    private String id;

    /**
     * 日志类型
     */
    @Field(type = FieldType.Keyword)
    private String logType;

    /**
     * 日志操作名称
     */
    @Field(type = FieldType.Keyword)
    private String logName;

    /**
     * 客户端IP
     */
    @Field(type = FieldType.Keyword)
    private String ip;

    /**
     * 请求参数
     */
    @Field(type = FieldType.Text)
    private String requestData;

    /**
     * 请求链接
     */
    @Field(type = FieldType.Text)
    private String requestUrl;

    /**
     * 结果
     */
    @Field(type = FieldType.Keyword)
    private Integer result;

    /**
     * 返回结果
     */
    @Field(type = FieldType.Text)
    private String responseData;

    /**
     * 异常描述
     */
    @Field(type = FieldType.Text)
    private String errorMessage;

    /**
     * 异常堆栈信息
     */
    @Field(type = FieldType.Text)
    private String errorStack;

    /**
     * 执行类名
     */
    @Field(type = FieldType.Text)
    private String className;

    /**
     * 执行方法名
     */
    @Field(type = FieldType.Text)
    private String methodName;

    @Field(type = FieldType.Long)
    private Long startTime;

    @Field(type = FieldType.Long)
    private Long endTime;

    @Field(type = FieldType.Long)
    private Long costMillis;

    @Field(type = FieldType.Keyword)
    private String userId;

    @Field(type = FieldType.Text)
    private String username;

    @Field(type = FieldType.Text)
    private String userInfo;

}
