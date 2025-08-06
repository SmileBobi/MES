package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelQueryEntity;
import cn.com.pinai.core.bean.resp.Response;

public interface MaintenancePersonnelService {
    void add(MaintenancePersonnelEntity entity);
    void edit(MaintenancePersonnelEntity entity);
    void del(String id);
    Response query(MaintenancePersonnelQueryEntity entity);
    Response queryById(String id);
    Response queryByPersonalNo(String personalNo);
    boolean checkPersonExist(String personalNo);
    boolean checkPersonExistWithType(String personalNo,String type);
}
