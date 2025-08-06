package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "日志表")
public class UacLogPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "请求参数关键字")
    private String requestData;

    @ApiModelProperty(value = "api（请求链接、请求方法、请求接口）关键字")
    private String api;

    @ApiModelProperty(value = "结果")
    private Integer result;

    @ApiModelProperty(value = "返参关键字")
    private String responseData;

    @ApiModelProperty(value = "开始时间区间")
    private List<Date> startTimeInterval;

    @ApiModelProperty(value = "用户信息（用户ID或用户名）关键字")
    private String user;

}