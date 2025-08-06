package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class AndonQueryReq extends PageQueryRequest {
    private String id;
    private String andonNo;
    private String status;
    private String machineType;
    private String deviceId;
    private Date alarmStartTime;
    private Date alarmEndTime;
    private String signInPersonalNo;
    private String removePersonalNo;
    private String signInDurationFrom;
    private String signInDurationTo;
    private String dealDurationFrom;
    private String dealDurationTo;
    private List<Date> alarmTimeInterval;
}