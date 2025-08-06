package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.AndonAlarmReq;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import cn.com.pinai.center.service.AlarmService;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alarm")
@Slf4j
@Api(tags = "设备告警")
public class AlarmController {

    @Autowired
    private AlarmService alarmService;

    /**
     * 设备主动告警
     * @param andonAlarmReq
     * @return
     */
    @PostMapping("sendAlarm")
    @ResponseBody
    public Response sendAlarm(@RequestBody AndonAlarmReq andonAlarmReq) {
        alarmService.sendAlarm(andonAlarmReq);
        return Response.OK_VOID;
    }

    /**
     * 条件查询
     * @param alarm
     * @return
     */
    @PostMapping("query")
    @ResponseBody
    public Response query(@RequestBody AlarmQueryEntity alarm){
        return alarmService.query(alarm);
    }

    /**
     * 设备发起告警查询
     * @param alarm
     * @return
     */
    @PostMapping("queryFromDevice")
    @ResponseBody
    public Response queryFromDevice(@RequestBody AlarmQueryEntity alarm){
        return alarmService.queryFromDevice(alarm);
    }

    /**
     * 安灯按钮发出发起告警查询
     * @param alarm
     * @return
     */
    @PostMapping("queryFromAndon")
    @ResponseBody
    public Response queryFromAndon(@RequestBody AlarmQueryEntity alarm){
        return alarmService.queryFromAndon(alarm);
    }

    /**
     * 单笔告警记录查询
     * @param id
     * @return
     */
    @PostMapping("queryById")
    @ResponseBody
    public Response queryById(@RequestParam("id")String id){
        return alarmService.queryById(id);
    }
}
