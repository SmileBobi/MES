package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.AndonAlarmReq;
import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.AlarmOutput;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface AlarmService {
    void add(AlarmEntity alarmEntity);
    void sendAlarm(AndonAlarmReq andonAlarmReq);
    void addInBatch(List<AlarmEntity> alarmEntityList);
    Response query(AlarmQueryEntity alarmQueryEntity);
    Response queryFromDevice(AlarmQueryEntity alarmQueryEntity);
    Response queryFromAndon(AlarmQueryEntity alarmQueryEntity);
    Response queryById(String id);
    List<AlarmEntity> queryByAndonId(String andonId);
    List<AlarmOutput> queryByAndonIdForExport(String andonId);
    /**
     * 宕机数量统计
     * @param downTimeReq
     * @return
     */
    Integer downTimeQuery(DownTimeReq downTimeReq);
}
