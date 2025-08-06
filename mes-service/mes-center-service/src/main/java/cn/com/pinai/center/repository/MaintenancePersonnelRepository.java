package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface MaintenancePersonnelRepository {
    void add(MaintenancePersonnelEntity entity);
    void edit(MaintenancePersonnelEntity entity);
    void del(String id);
    PageResult<MaintenancePersonnelEntity> query(MaintenancePersonnelQueryEntity entity);
    MaintenancePersonnelEntity queryById(String id);
    MaintenancePersonnelEntity queryByPersonalNo(String personalNo);
    boolean checkPersonExist(String personalNo);
    boolean checkPersonExistWithType(String personalNo,String type);
}
