package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.bean.entity.AlarmComparisonQueryEntity;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface AlarmComparisonService {
    void add(AlarmComparisonEntity entity);
    void edit(AlarmComparisonEntity entity);
    void del(String id);
    PageResult<AlarmComparisonEntity> query(AlarmComparisonQueryEntity entity);
    AlarmComparisonEntity queryById(String id);
    String getDescByCodeAndDevice(String code,String deviceId);
}
