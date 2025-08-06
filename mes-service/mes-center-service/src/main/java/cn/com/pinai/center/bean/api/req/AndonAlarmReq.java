package cn.com.pinai.center.bean.api.req;

import lombok.Data;

import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 15:14
 */
@Data
public class AndonAlarmReq {
    private String deviceId;
    private List<String> codeList;

}
