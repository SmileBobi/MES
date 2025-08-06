package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelQueryEntity;
import cn.com.pinai.center.repository.MaintenancePersonnelRepository;
import cn.com.pinai.center.service.MaintenancePersonnelService;
import cn.com.pinai.core.bean.resp.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:44
 */
@Service
public class MaintenancePersonnelServiceImpl implements MaintenancePersonnelService {

    @Autowired
    private MaintenancePersonnelRepository repository;

    @Override
    public void add(MaintenancePersonnelEntity entity) {
        repository.add(entity);
    }

    @Override
    public void edit(MaintenancePersonnelEntity entity) {
        repository.edit(entity);
    }

    @Override
    public void del(String id){
        repository.del(id);
    }

    @Override
    public Response query(MaintenancePersonnelQueryEntity entity) {
        return Response.ok(repository.query(entity));
    }

    @Override
    public Response queryById(String id){
        return Response.ok(repository.queryById(id));
    }

    @Override
    public Response queryByPersonalNo(String personalNo){
        return Response.ok(repository.queryByPersonalNo(personalNo));
    }

    @Override
    public boolean checkPersonExist(String personalNo){
        return repository.checkPersonExist(personalNo);
    }

    @Override
    public boolean checkPersonExistWithType(String personalNo,String type){
        return repository.checkPersonExistWithType(personalNo,type);
    }
}
