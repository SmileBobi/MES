package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "返回参数")
public class AlarmOutput extends CommonOutput {
    private String id;
    private String code;
    private String description;
    private String deviceId;
    private Date alarmTime;
    private String andonId;
    private String origin;

    public AlarmOutput() {
    }

    public AlarmOutput(String id, String code, String description) {
        this.id = id;
        this.code = code;
        this.description = description;
    }
}