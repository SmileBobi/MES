package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.AlarmOutput;
import cn.com.pinai.center.bean.api.resp.AlarmRes;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface AlarmRepository {
    void add(AlarmEntity alarmEntity);
    void addInBatch(List<AlarmEntity> alarmEntityList);
    PageResult<AlarmRes> query(AlarmQueryEntity alarmQueryEntity);
    AlarmRes queryById(String id);
    List<AlarmEntity> queryByAndonId(String andonId);
    List<AlarmOutput> queryByAndonIdForExport(String andonId);

    /**
     * 宕机数量统计
     * @param downTimeReq
     * @return
     */
    Integer downTimeQuery(DownTimeReq downTimeReq);
}
