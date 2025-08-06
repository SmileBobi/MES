package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.bean.entity.AlarmComparisonQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface AlarmComparisonRepository {
    void add(AlarmComparisonEntity entity);
    void edit(AlarmComparisonEntity entity);
    void del(String id);
    PageResult<AlarmComparisonEntity> query(AlarmComparisonQueryEntity entity);
    AlarmComparisonEntity queryById(String id);
    String getDescByCodeAndDevice(String code,String deviceId);
    boolean checkExist(String deviceId,String code);
    boolean checkExistExcept(String deviceId,String code,String id);
}
