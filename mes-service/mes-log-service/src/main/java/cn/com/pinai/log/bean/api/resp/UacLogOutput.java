package cn.com.pinai.log.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ApiModel(value = "日志表")
public class UacLogOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private String id;

    @ApiModelProperty(value = "日志类型")
    private String logType;

    @ApiModelProperty(value = "日志操作名称")
    private String logName;

    @ApiModelProperty(value = "客户端IP")
    private String ip;

    @ApiModelProperty(value = "请求参数")
    private String requestData;

    @ApiModelProperty(value = "请求链接")
    private String requestUrl;

    @ApiModelProperty(value = "结果")
    private Integer result;

    @ApiModelProperty(value = "返回结果")
    private String responseData;

    @ApiModelProperty(value = "异常描述")
    private String errorMessage;

    @ApiModelProperty(value = "异常堆栈信息")
    private String errorStack;

    @ApiModelProperty(value = "执行类名")
    private String className;

    @ApiModelProperty(value = "执行方法名")
    private String methodName;

    @ApiModelProperty(value = "")
    private Date startTime;

    @ApiModelProperty(value = "")
    private Date endTime;

    @ApiModelProperty(value = "")
    private Long costMillis;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "")
    private String userInfo;

}